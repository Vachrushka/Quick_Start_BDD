public class FragmentReplacer {
    // Константы для сообщений об ошибках и регулярных выражениях
    public static final String NOT_FOUND_VARS_FOR_DYNAMIC_FRAGMENTS = "Следующие переменные не были переданы в динамический фрагмент из сценария '%s' для шага '%s': %s\n";
    public static final String FOUND_MORE_ONE_FRAGMENT = "Найдено более одного фрагмента с наименованием и путем:\n%s";
    public static final String FRAGMENT_NOT_EXIST = "Нет такого фрагмента с названием - '%s'.";
    public static final String LANGUAGE_IS_NOT_SAME = "Язык фрагмента не совпадает с языком сценария! Сценарий: '%s', Фрагмент: '%s'";

    public static final String REGEX_FRAGMENT = "^вызвать фрагмент \"(.+)\"$";
    public static final String REGEX_FRAGMENT_SPOILER = "^ФРАГМЕНТ \"(.+)\"$";
    public static final String FEATURE_SUFFIX = ".feature";
    public static final String FRAGMENT_TAG = "@fragment";
    private static final String REGEX_VALUE = "<%s>";
    private static final String REGEX_EXAMPLE = "<(.*)>";

    private List<Feature> features; // Список фич
    private Map<Pickle, String> scenarioLanguageMap; // Карта языков сценариев
    private MutableValueGraph<Object, String> fragmentsGraph; // Граф для фрагментов
    private Assertion assertion; // Объект для проверки утверждений

    /**
     * Конструктор класса FragmentReplacer.
     *
     * @param features  Список фич для обработки.
     * @param assertion Объект для проверки утверждений.
     * @throws IOException Если произошла ошибка при чтении файлов.
     */
    public FragmentReplacer(List<Feature> features, Assertion assertion) throws IOException {
        this.assertion = assertion;
        this.features = cacheFragmentsToFeatures(features);
        this.scenarioLanguageMap = cacheScenarioLanguage(this.features);
        Map<String, Pickle> fragmentsMap = cacheFragmentsAsMap(this.features);
        this.fragmentsGraph = cacheFragmentsAsGraph(this.features, fragmentsMap, this.scenarioLanguageMap);
    }

    /**
     * Проверяет, соответствует ли предложение заданному регулярному выражению.
     *
     * @param sentence Предложение для проверки.
     * @param regex    Регулярное выражение.
     * @return true, если есть совпадение, иначе false.
     */
    public static Boolean getMatch(String sentence, String regex) {
        if (sentence != null && regex != null) {
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(sentence);
            return matcher.find();
        }
        return null;
    }

    /**
     * Получает значение совпадения по номеру группы из регулярного выражения.
     *
     * @param sentence    Предложение для проверки.
     * @param regex       Регулярное выражение.
     * @param groupNumber Номер группы, значение которой нужно получить.
     * @return Значение группы, если найдено, иначе null.
     */
    public static String getMatchValueByGroupNumber(String sentence, String regex, int groupNumber) {
        if (sentence != null && regex != null) {
            sentence = sentence.trim();
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(sentence);
            if (matcher.find()) {
                return matcher.group(groupNumber);
            }
        }
        return null;
    }

    /**
     * Заменяет фрагменты в сценариях.
     *
     * @throws IllegalAccessException Если произошла ошибка доступа к полям.
     */
    public void replace() throws IllegalAccessException {
        while (!fragmentsGraph.edges().isEmpty()) {
            int fragmentsGraphSize = fragmentsGraph.edges().size();

            for (EndpointPair edge : new ArrayList<>(fragmentsGraph.edges())) {
                Pickle fragment = (Pickle) edge.nodeV();
                Pickle scenario = (Pickle) edge.nodeU();

                if (isTerminal(fragment)) {
                    replaceFragmentInScenario(scenario, fragment);
                    fragmentsGraph.removeEdge(scenario, fragment);
                }
            }

            // Проверка на бесконечный цикл
            if (fragmentsGraphSize == fragmentsGraph.edges().size()) {
                throw new AssertionError("Fragments replacing is no longer performed, it will lead to an infinite loop. Interrupting...");
            }
        }
    }

    /**
     * Загружает фича файлы из папки с фрагментами.
     *
     * @return Лист Feature файлов.
     * @throws IOException Если произошла ошибка при чтении файлов.
     */
    private List<Feature> cacheFragmentsToFeatures(List<Feature> features) throws IOException {
        List<FeatureWithLines> featurePaths = new ArrayList();
        StringBuilder pathBuilder = getParentPath("fragments");

        // Получение всех файлов с расширением .feature
        List<Path> collect = Files.walk(Paths.get(pathBuilder.toString()))
                .filter(p -> p.toAbsolutePath().toString().endsWith(FEATURE_SUFFIX))
                .collect(Collectors.toList());
        collect.forEach(p -> {
            featurePaths.add(FeatureWithLines.create(p.toUri(), Collections.emptyList()));
        });

        List<URI> uriList = featurePaths.stream().map(p -> p.uri()).collect(Collectors.toList());
        List<Feature> loadedFeaturesList = new ArrayList<>();
        FeatureParser featureParser = new FeatureParser(() -> UUID.randomUUID());

        // Парсинг фича файлов
        Iterator<URI> iterator = uriList.iterator();
        while (iterator.hasNext()) {
            URI uri = iterator.next();
            StringBuilder stringBuilder = new StringBuilder();
            Files.readAllLines(Paths.get(uri)).forEach(p -> stringBuilder.append(p).append("\n"));
            GherkinResource gherkinResource = new GherkinResource(stringBuilder.toString(), uri);
            Optional<Feature> feature = featureParser.parseResource(gherkinResource);
            feature.ifPresent(loadedFeaturesList::add);
        }

        // Объединение загруженных фич с переданными
        return Stream.concat(features.stream(), loadedFeaturesList.stream()).collect(Collectors.toList());
    }

    /**
     * Кэширует языки сценариев из фич.
     *
     * @param features Список фич.
     * @return Карта сценариев и их языков.
     */
    private Map<Pickle, String> cacheScenarioLanguage(List<Feature> features) {
        Map<Pickle, String> scenarioLanguageMap = new HashMap<>();
        for (Feature feature : features) {
            List<Pickle> pickles = feature.getPickles();
            for (Pickle pickle : pickles) {
                scenarioLanguageMap.put(pickle, pickle.getLanguage());
            }
        }
        return scenarioLanguageMap;
    }

    /**
     * Кэширует фрагменты в виде карты.
     *
     * @param features Список фич.
     * @return Карта фрагментов.
     */
    private Map<String, Pickle> cacheFragmentsAsMap(List<Feature> features) {
        Map<String, Pickle> fragments = new HashMap<>();

        List<Pickle> collect = features.stream().map(Feature::getPickles).flatMap(List::stream).collect(Collectors.toList());

        // Проверка на наличие нескольких фрагментов с одинаковым именем
        for (Pickle pickle : collect) {
            if (isFragmentTagContains(pickle.getTags())) {
                List<Pickle> pickles = collect.stream()
                        .filter(p -> isFragmentTagContains(p.getTags()))
                        .filter(p -> p.getName().equalsIgnoreCase(pickle.getName()))
                        .collect(Collectors.toList());
                if (pickles.size() > 1) {
                    StringBuilder stringBuilder = new StringBuilder();
                    pickles.forEach(p -> stringBuilder.append(p.getName()).append(", ").append(p.getUri().getPath()).append(";\n"));
                    assertion.fail(String.format(FOUND_MORE_ONE_FRAGMENT, stringBuilder.toString()));
                }
            }
        }

        // Заполнение карты фрагментов
        for (Feature feature : features) {
            List<Pickle> pickles = feature.getPickles();
            for (Pickle pickle : pickles) {
                List<String> tags = pickle.getTags();
                if (isFragmentTagContains(tags)) {
                    fragments.put(pickle.getName(), pickle);
                }
            }
        }

        return fragments;
    }

    /**
     * Кэширует фрагменты в виде графа.
     *
     * @param features        Список фич.
     * @param fragmentsMap    Карта фрагментов.
     * @param scenarioLanguageMap Карта языков сценариев.
     * @return Граф фрагментов.
     */
    private MutableValueGraph<Object, String> cacheFragmentsAsGraph(List<Feature> features,
                                                                    Map<String, Pickle> fragmentsMap,
                                                                    Map<Pickle, String> scenarioLanguageMap) {
        MutableValueGraph<Object, String> graph = ValueGraphBuilder.directed().allowsSelfLoops(false).build();

        for (Feature feature : features) {
            List<Pickle> pickleList = feature.getPickles().stream().filter(pickle1 -> isScenario(pickle1)).collect(Collectors.toList());

            for (Pickle pickle : pickleList) {
                addGraphNode(graph, pickle, fragmentsMap, scenarioLanguageMap);
            }
        }

        return graph;
    }

    /**
     * Добавляет узел в граф фрагментов.
     *
     * @param graph             Граф, в который добавляется узел.
     * @param scenario          Сценарий, который добавляется как узел.
     * @param fragmentsMap      Карта фрагментов.
     * @param scenarioLanguageMap Карта языков сценариев.
     */
    private void addGraphNode(MutableValueGraph graph,
                              Pickle scenario,
                              Map<String, Pickle> fragmentsMap,
                              Map<Pickle, String> scenarioLanguageMap) {
        graph.addNode(scenario);
        String scenarioLanguage = scenarioLanguageMap.get(scenario);
        List<Step> steps = scenario.getSteps();

        for (Step step : steps) {
            if (getMatch(step.getText(), REGEX_FRAGMENT_SPOILER)) {
                assertion.fail(String.format("Для использования фрагментов используйте другой шаг: %s\n Путь к фича-файлу: %s", REGEX_FRAGMENT, scenario.getUri().getPath()));
            }
            String fragmentName = getFragmentName(step);
            if (fragmentName != null) {
                String fragmentNameFromMap = fragmentsMap.keySet().stream()
                        .filter(key -> key.equalsIgnoreCase(fragmentName))
                        .findAny().orElse(null);
                Pickle pickle = fragmentsMap.get(fragmentNameFromMap);

                if (pickle == null) {
                    // Фрагмент не найден
                    assertion.fail(String.format(FRAGMENT_NOT_EXIST, fragmentName));
                } else {
                    String fragmentLanguage = pickle.getLanguage();
                    assertion.assertEquals(scenarioLanguage, fragmentLanguage, String.format(LANGUAGE_IS_NOT_SAME, scenarioLanguage, fragmentLanguage));

                    graph.putEdgeValue(scenario, pickle, "");

                    addGraphNode(graph, pickle, fragmentsMap, scenarioLanguageMap);
                }
            }
        }
    }

    /**
     * Проверяет, содержит ли список тегов тег фрагмента.
     *
     * @param tags Список тегов.
     * @return true, если тег фрагмента найден, иначе false.
     */
    private boolean isFragmentTagContains(List<String> tags) {
        return tags.stream().anyMatch(tag -> tag.equals(FRAGMENT_TAG));
    }

    /**
     * Проверяет, является ли Pickle сценарием.
     *
     * @param pickle Pickle для проверки.
     * @return true, если это сценарий, иначе false.
     */
    private boolean isScenario(Pickle pickle) {
        List<String> tags = pickle.getTags();
        return tags.stream().noneMatch(tag -> tag.equals(FRAGMENT_TAG));
    }

    /**
     * Проверяет, является ли узел терминальным в графе.
     *
     * @param node Узел для проверки.
     * @return true, если узел терминальный, иначе false.
     */
    private boolean isTerminal(Object node) {
        for (EndpointPair edge : fragmentsGraph.edges()) {
            if (edge.nodeU().equals(node)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Заменяет фрагмент в сценарии.
     *
     * @param scenario Сценарий, в котором происходит замена.
     * @param fragment Фрагмент, который будет заменен.
     * @throws IllegalAccessException Если произошла ошибка доступа к полям.
     */
    private void replaceFragmentInScenario(Pickle scenario, Pickle fragment) throws IllegalAccessException {
        List<Step> replacementSteps = new ArrayList<>();

        for (Step step : scenario.getSteps()) {
            String fragmentName = getFragmentName(step);
            if (fragmentName != null && !fragmentName.isEmpty() && fragmentName.equalsIgnoreCase(fragment.getName())) {
                Step mockStep = getMockStep(step, fragment);
                replacementSteps.add(mockStep);
                replacementSteps.addAll(replaceSteps(step, fragment.getSteps(), fragment.getLanguage(), scenario));
                replacementSteps.add(mockStep);
            } else {
                replacementSteps.add(step);
            }
        }
        FieldUtils.writeField(scenario, "steps", replacementSteps, true);
    }

    /**
     * Генерирует шаг-заглушку, который в отчете подменяется на спойлер.
     *
     * @param step     Шаг "вызвать фрагмент".
     * @param fragment Сценарий-фрагмент.
     * @return Шаг ФРАГМЕНТ "название фрагмента".
     */
    private Step getMockStep(Step step, Pickle fragment) {
        IGherkinDialectProvider dialectProvider = new GherkinDialectProvider();
        GherkinDialect dialect = dialectProvider.getDialect(fragment.getLanguage(), null);
        Location location = step.getLocation();
        return new CustomStep(
                step.getId(),
                String.format("ФРАГМЕНТ \"%s\"", fragment.getName()),
                new ArrayList<>(),
                Object.class,
                dialect,
                step.getPreviousGivenWhenThenKeyword(),
                new Location(location.getLine(), location.getColumn()),
                step.getKeyword());
    }

    /**
     * Получает имя фрагмента из шага.
     *
     * @param step Шаг, из которого нужно получить имя фрагмента.
     * @return Имя фрагмента, если найдено, иначе null.
     */
    private String getFragmentName(Step step) {
        return getMatchValueByGroupNumber(step.getText(), REGEX_FRAGMENT, 1);
    }

    /**
     * Заменяет шаги сценария на шаги фрагмента.
     *
     * @param scenarioStep Шаг сценария.
     * @param fragmentsSteps Шаги фрагмента.
     * @param language Язык сценария.
     * @param scenario Сценарий, в котором происходит замена.
     * @return Список замененных шагов.
     */
    private List<Step> replaceSteps(Step scenarioStep, List<Step> fragmentsSteps, String language, Pickle scenario) {
        DataTableArgument argument = (DataTableArgument) scenarioStep.getArgument();
        List<Step> replacementSteps = new ArrayList<>();

        if (argument != null) {
            Class argumentType = Object.class;
            List<List<String>> lines = argument.cells();
            checkArguments(lines, scenario);
            for (Step fragmentStep : fragmentsSteps) {
                List<List<String>> replaceFragmentLines = new ArrayList<>();
                if (fragmentStep.getArgument() instanceof DataTableArgument) {
                    argumentType = DataTableArgument.class;
                    // Замена данных в таблице, если она есть у шага
                    DataTableArgument fragmentStepArgument = (DataTableArgument) fragmentStep.getArgument();
                    if (fragmentStepArgument != null) {
                        for (List<String> fragmentLines : fragmentStepArgument.cells()) {
                            for (List<String> line : lines) {
                                String regex = String.format(REGEX_VALUE, line.get(0));
                                fragmentLines = fragmentLines.stream().map(p -> p.replace(regex, line.get(1))).collect(Collectors.toList());
                            }
                            StringBuilder values = new StringBuilder();
                            for (String fragmentLine : fragmentLines) {
                                if (getMatch(fragmentLine, REGEX_EXAMPLE)) {
                                    values.append(getMatchValueByGroupNumber(fragmentLine, REGEX_EXAMPLE, 1)).append(" ");
                                }
                            }
                            if (values.length() != 0) {
                                assertion.fail(
                                        String.format(NOT_FOUND_VARS_FOR_DYNAMIC_FRAGMENTS,
                                                scenario.getName(),
                                                fragmentStep.getText(),
                                                values.toString()));
                            }
                            replaceFragmentLines.add(fragmentLines);
                        }
                    }
                } else if (fragmentStep.getArgument() instanceof DocStringArgument) {
                    argumentType = DocStringArgument.class;
                    // Замена данных в DocStringArgument, если есть у шага
                    DocStringArgument fragmentStepArgument = (DocStringArgument) fragmentStep.getArgument();
                    if (fragmentStepArgument != null) {
                        String content = fragmentStepArgument.getContent();
                        for (List<String> line : lines) {
                            String regex = String.format(REGEX_VALUE, line.get(0));
                            content = content.replace(regex, line.get(1));
                        }
                        checkVarsForDynamicFragments(content, scenario, fragmentStep);
                        replaceFragmentLines.add(Collections.singletonList(content));
                    }
                }

                // Замена в текстовке шага
                String replaceValue = fragmentStep.getText();
                for (List<String> line : lines) {
                    String regex = String.format(REGEX_VALUE, line.get(0));
                    if (getMatch(fragmentStep.getText(), regex)) {
                        replaceValue = replaceValue.replace(regex, line.get(1));
                    }
                }
                checkVarsForDynamicFragments(replaceValue, scenario, fragmentStep);

                IGherkinDialectProvider dialectProvider = new GherkinDialectProvider();
                GherkinDialect dialect = dialectProvider.getDialect(language, null);
                Location location = fragmentStep.getLocation();
                Step replaceStep = new CustomStep(
                        fragmentStep.getId(),
                        replaceValue,
                        replaceFragmentLines,
                        argumentType,
                        dialect,
                        fragmentStep.getPreviousGivenWhenThenKeyword(),
                        new Location(location.getLine(), location.getColumn()),
                        fragmentStep.getKeyword());
                replacementSteps.add(replaceStep);
            }

            return replacementSteps;
        } else {
            return fragmentsSteps;
        }
    }

    /**
     * Проверяет аргументы на корректность.
     *
     * @param lines   Список строк аргументов.
     * @param scenario Сценарий для проверки.
     */
    private void checkArguments(List<List<String>> lines, Pickle scenario) {
        lines.forEach(line ->
                assertion.assertEquals(
                        line.size(),
                        2,
                        String.format("Количество значений в таблице не равно двум. Актуальное значение: %s. Путь '%s', наименование сценария '%s'.",
                                line.size(),
                                scenario.getUri().getPath(),
                                scenario.getName()
                        )
                )
        );
    }

    /**
     * Проверяет переменные для динамических фрагментов.
     *
     * @param value        Значение для проверки.
     * @param scenario     Сценарий, в котором происходит проверка.
     * @param fragmentStep Шаг фрагмента для проверки.
     */
    private void checkVarsForDynamicFragments(String value, Pickle scenario, Step fragmentStep) {
        if (getMatch(value, REGEX_EXAMPLE)) {
            assertion.fail(
                    String.format(NOT_FOUND_VARS_FOR_DYNAMIC_FRAGMENTS,
                            scenario.getName(),
                            fragmentStep.getText(),
                            getMatchValueByGroupNumber(value, REGEX_EXAMPLE, 1)));
        }
    }

    /**
     * Метод для составления полного пути до директории или файла.
     *
     * @param packages Массив наименований папок или файла (в конце).
     * @return Полный путь до директории или файла.
     */
    private StringBuilder getParentPath(String... packages) {
        StringBuilder pathBuilder = new StringBuilder();
        String separator = System.getProperty("file.separator");
        if (!System.getProperty("base.dir", "").isEmpty()) {
            pathBuilder.append(System.getProperty("base.dir"));
        } else {
            pathBuilder.append(System.getProperty("user.dir"));
        }
        for (String packageName : packages) {
            if (pathBuilder.toString().endsWith(separator)) {
                pathBuilder.append(packageName);
            } else {
                pathBuilder.append(separator).append(packageName);
            }
        }

        return pathBuilder;
    }
}