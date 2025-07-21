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
    private Map<Pickle, String> scenarioLanguageMap; // Словарь языков сценариев
    private MutableValueGraph<Object, String> fragmentsGraph; // Граф для хранения фрагментов
    private Assertion assertion; // Объект для выполнения утверждений

    /**
     * Конструктор класса FragmentReplacer.
     *
     * @param features Список фич для обработки.
     * @param assertion Объект для выполнения утверждений.
     * @throws IOException Если возникает ошибка при загрузке фич.
     */
    public FragmentReplacer(List<Feature> features, Assertion assertion) throws IOException {
        this.assertion = assertion;
        this.features = cacheFragmentsToFeatures(features); // Кэширование фич
        this.scenarioLanguageMap = cacheScenarioLanguage(this.features); // Кэширование языков сценариев
        Map<String, Pickle> fragmentsMap = cacheFragmentsAsMap(this.features); // Кэширование фрагментов в виде карты
        this.fragmentsGraph = cacheFragmentsAsGraph(this.features, fragmentsMap, this.scenarioLanguageMap); // Кэширование фрагментов в граф
    }

    /**
     * Проверяет, соответствует ли предложение заданному регулярному выражению.
     *
     * @param sentence Предложение для проверки.
     * @param regex Регулярное выражение для проверки.
     * @return true, если найдено совпадение, иначе false.
     */
    public static Boolean getMatch(String sentence, String regex) {
        if (sentence != null && regex != null) {
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(sentence);
            return matcher.find();
        }
        return null; // Возвращает null, если одно из значений null
    }

    /**
     * Получает значение совпадения по номеру группы из регулярного выражения.
     *
     * @param sentence Предложение для проверки.
     * @param regex Регулярное выражение для проверки.
     * @param groupNumber Номер группы для получения значения.
     * @return Значение группы, если найдено совпадение, иначе null.
     */
    public static String getMatchValueByGroupNumber(String sentence, String regex, int groupNumber) {
        if (sentence != null && regex != null) {
            sentence = sentence.trim();
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(sentence);
            if (matcher.find()) {
                return matcher.group(groupNumber); // Возвращает значение группы
            }
        }
        return null; // Возвращает null, если совпадение не найдено
    }

    /**
     * Заменяет фрагменты в сценариях.
     *
     * @throws IllegalAccessException Если возникает ошибка доступа к полям.
     */
    public void replace() throws IllegalAccessException {
        while (!fragmentsGraph.edges().isEmpty()) {
            int fragmentsGraphSize = fragmentsGraph.edges().size(); // Получаем размер графа фрагментов

            for (EndpointPair edge : new ArrayList<>(fragmentsGraph.edges())) {
                Pickle fragment = (Pickle) edge.nodeV(); // Получаем фрагмент
                Pickle scenario = (Pickle) edge.nodeU(); // Получаем сценарий

                if (isTerminal(fragment)) { // Проверяем, является ли фрагмент терминальным
                    replaceFragmentInScenario(scenario, fragment); // Заменяем фрагмент в сценарии
                    fragmentsGraph.removeEdge(scenario, fragment); // Удаляем ребро из графа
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
     * @throws IOException Если возникает ошибка при чтении файлов.
     */
    private List<Feature> cacheFragmentsToFeatures(List<Feature> features) throws IOException {
        List<FeatureWithLines> featurePaths = new ArrayList(); // Список путей к фичам
        StringBuilder pathBuilder = getParentPath("fragments"); // Получаем путь к папке с фрагментами

        // Получаем все файлы с расширением .feature в указанной директории
        List<Path> collect = Files.walk(Paths.get(pathBuilder.toString()))
                .filter(p -> p.toAbsolutePath().toString().endsWith(FEATURE_SUFFIX))
                .collect(Collectors.toList());
        collect.forEach(p -> {
            featurePaths.add(FeatureWithLines.create(p.toUri(), Collections.emptyList())); // Добавляем пути к фичам
        });

        List<URI> uriList = featurePaths.stream().map(p -> p.uri()).collect(Collectors.toList()); // Получаем список URI фич
        List<Feature> loadedFeaturesList = new ArrayList<>(); // Список загруженных фич
        FeatureParser featureParser = new FeatureParser(() -> UUID.randomUUID()); // Создаем парсер фич

        Iterator<URI> iterator = uriList.iterator();
        while (iterator.hasNext()) {
            URI uri = iterator.next();
            StringBuilder stringBuilder = new StringBuilder();
            Files.readAllLines(Paths.get(uri)).forEach(p -> stringBuilder.append(p).append("\n")); // Читаем содержимое файла
            GherkinResource gherkinResource = new GherkinResource(stringBuilder.toString(), uri); // Создаем ресурс Gherkin
            Optional<Feature> feature = featureParser.parseResource(gherkinResource); // Парсим ресурс в фичу
            feature.ifPresent(loadedFeaturesList::add); // Добавляем загруженную фичу в список
        }

        return Stream.concat(features.stream(), loadedFeaturesList.stream()).collect(Collectors.toList()); // Возвращаем объединенный список фич
    }

    /**
     * Кэширует языки сценариев из списка фич.
     *
     * @param features Список фич.
     * @return Словарь, где ключ - сценарий, значение - язык сценария.
     */
    private Map<Pickle, String> cacheScenarioLanguage(List<Feature> features) {
        Map<Pickle, String> scenarioLanguageMap = new HashMap<>(); // Словарь для хранения языков сценариев
        for (Feature feature : features) {
            List<Pickle> pickles = feature.getPickles(); // Получаем список сценариев из фичи
            for (Pickle pickle : pickles) {
                scenarioLanguageMap.put(pickle, pickle.getLanguage()); // Кэшируем язык сценария
            }
        }
        return scenarioLanguageMap; // Возвращаем словарь языков сценариев
    }

    /**
     * Кэширует фрагменты в виде карты.
     *
     * @param features Список фич.
     * @return Словарь, где ключ - имя фрагмента, значение - Pickle фрагмента.
     */
    private Map<String, Pickle> cacheFragmentsAsMap(List<Feature> features) {
        Map<String, Pickle> fragments = new HashMap<>(); // Словарь для хранения фрагментов

        // Получаем список всех Pickle из фич
        List<Pickle> collect = features.stream().map(Feature::getPickles).flatMap(List::stream).collect(Collectors.toList());

        for (Pickle pickle : collect) {
            if (isFragmentTagContains(pickle.getTags())) { // Проверяем, содержит ли сценарий тег фрагмента
                List<Pickle> pickles = collect.stream()
                        .filter(p -> isFragmentTagContains(p.getTags())) // Фильтруем сценарии с тегом фрагмента
                        .filter(p -> p.getName().equalsIgnoreCase(pickle.getName())) // Сравниваем имена фрагментов
                        .collect(Collectors.toList());
                if (pickles.size() > 1) { // Если найдено более одного фрагмента с таким именем
                    StringBuilder stringBuilder = new StringBuilder();
                    pickles.forEach(p -> stringBuilder.append(p.getName()).append(", ").append(p.getUri().getPath()).append(";\n"));
                    assertion.fail(String.format(FOUND_MORE_ONE_FRAGMENT, stringBuilder.toString())); // Вызываем ошибку
                }
            }
        }

        for (Feature feature : features) {
            List<Pickle> pickles = feature.getPickles(); // Получаем список сценариев из фичи
            for (Pickle pickle : pickles) {
                List<String> tags = pickle.getTags(); // Получаем теги сценария
                if (isFragmentTagContains(tags)) { // Проверяем, содержит ли сценарий тег фрагмента
                    fragments.put(pickle.getName(), pickle); // Кэшируем фрагмент
                }
            }
        }

        return fragments; // Возвращаем словарь фрагментов
    }

    /**
     * Кэширует фрагменты в граф.
     *
     * @param features Список фич.
     * @param fragmentsMap Словарь фрагментов.
     * @param scenarioLanguageMap Словарь языков сценариев.
     * @return Граф фрагментов.
     */
    private MutableValueGraph<Object, String> cacheFragmentsAsGraph(List<Feature> features,
                                                                    Map<String, Pickle> fragmentsMap,
                                                                    Map<Pickle, String> scenarioLanguageMap) {
        MutableValueGraph<Object, String> graph = ValueGraphBuilder.directed().allowsSelfLoops(false).build(); // Создаем направленный граф

        for (Feature feature : features) {
            List<Pickle> pickleList = feature.getPickles().stream().filter(pickle1 -> isScenario(pickle1)).collect(Collectors.toList()); // Фильтруем сценарии

            for (Pickle pickle : pickleList) {
                addGraphNode(graph, pickle, fragmentsMap, scenarioLanguageMap); // Добавляем узел в граф
            }
        }

        return graph; // Возвращаем граф фрагментов
    }

    /**
     * Добавляет узел в граф.
     *
     * @param graph Граф, в который добавляется узел.
     * @param scenario Сценарий, который добавляется как узел.
     * @param fragmentsMap Словарь фрагментов.
     * @param scenarioLanguageMap Словарь языков сценариев.
     */
    private void addGraphNode(MutableValueGraph graph,
                              Pickle scenario,
                              Map<String, Pickle> fragmentsMap,
                              Map<Pickle, String> scenarioLanguageMap) {
        graph.addNode(scenario); // Добавляем сценарий как узел
        String scenarioLanguage = scenarioLanguageMap.get(scenario); // Получаем язык сценария
        List<Step> steps = scenario.getSteps(); // Получаем шаги сценария

        for (Step step : steps) {
            if (getMatch(step.getText(), REGEX_FRAGMENT_SPOILER)) { // Проверяем, является ли шаг спойлером
                assertion.fail(String.format("Для использования фрагментов используйте другой шаг: %s\n Путь к фича-файлу: %s", REGEX_FRAGMENT, scenario.getUri().getPath())); // Вызываем ошибку
            }
            String fragmentName = getFragmentName(step); // Получаем имя фрагмента
            if (fragmentName != null) {
                String fragmentNameFromMap = fragmentsMap.keySet().stream()
                        .filter(key -> key.equalsIgnoreCase(fragmentName)) // Ищем имя фрагмента в карте
                        .findAny().orElse(null);
                Pickle pickle = fragmentsMap.get(fragmentNameFromMap); // Получаем фрагмент из карты

                if (pickle == null) {
                    // Если фрагмент не найден, вызываем ошибку
                    assertion.fail(String.format(FRAGMENT_NOT_EXIST, fragmentName));
                } else {
                    String fragmentLanguage = pickle.getLanguage(); // Получаем язык фрагмента
                    assertion.assertEquals(scenarioLanguage, fragmentLanguage, String.format(LANGUAGE_IS_NOT_SAME, scenarioLanguage, fragmentLanguage)); // Сравниваем языки

                    graph.putEdgeValue(scenario, pickle, ""); // Добавляем ребро в граф

                    addGraphNode(graph, pickle, fragmentsMap, scenarioLanguageMap); // Рекурсивно добавляем узел фрагмента в граф
                }
            }
        }
    }

    /**
     * Проверяет, содержит ли список тегов тег фрагмента.
     *
     * @param tags Список тегов.
     * @return true, если содержит, иначе false.
     */
    private boolean isFragmentTagContains(List<String> tags) {
        return tags.stream().anyMatch(tag -> tag.equals(FRAGMENT_TAG)); // Проверяем наличие тега
    }

    /**
     * Проверяет, является ли Pickle сценарием.
     *
     * @param pickle Pickle для проверки.
     * @return true, если это сценарий, иначе false.
     */
    private boolean isScenario(Pickle pickle) {
        List<String> tags = pickle.getTags(); // Получаем теги
        return tags.stream().noneMatch(tag -> tag.equals(FRAGMENT_TAG)); // Проверяем отсутствие тега фрагмента
    }

    /**
     * Проверяет, является ли узел терминальным.
     *
     * @param node Узел для проверки.
     * @return true, если терминальный, иначе false.
     */
    private boolean isTerminal(Object node) {
        for (EndpointPair edge : fragmentsGraph.edges()) {
            if (edge.nodeU().equals(node)) { // Если узел имеет исходящие ребра, он не терминальный
                return false;
            }
        }

        return true; // Узел терминальный
    }

    /**
     * Заменяет фрагмент в сценарии.
     *
     * @param scenario Сценарий, в котором происходит замена.
     * @param fragment Фрагмент, который будет заменен.
     * @throws IllegalAccessException Если возникает ошибка доступа к полям.
     */
    private void replaceFragmentInScenario(Pickle scenario, Pickle fragment) throws IllegalAccessException {
        List<Step> replacementSteps = new ArrayList<>(); // Список для хранения замененных шагов

        for (Step step : scenario.getSteps()) {
            String fragmentName = getFragmentName(step); // Получаем имя фрагмента
            if (fragmentName != null && !fragmentName.isEmpty() && fragmentName.equalsIgnoreCase(fragment.getName())) { // Если имя совпадает с именем фрагмента
                Step mockStep = getMockStep(step, fragment); // Получаем шаг-заглушку
                replacementSteps.add(mockStep); // Добавляем шаг-заглушку
                replacementSteps.addAll(replaceSteps(step, fragment.getSteps(), fragment.getLanguage(), scenario)); // Заменяем шаги фрагмента
                replacementSteps.add(mockStep); // Добавляем шаг-заглушку снова
            } else {
                replacementSteps.add(step); // Добавляем оригинальный шаг
            }
        }
        FieldUtils.writeField(scenario, "steps", replacementSteps, true); // Записываем замененные шаги в сценарий
    }

    /**
     * Генерирует шаг-заглушку, который в аллюр отчете подменяется на спойлер.
     *
     * @param step Шаг "вызвать фрагмент".
     * @param fragment Сценарий-фрагмент.
     * @return Шаг ФРАГМЕНТ "название фрагмента".
     */
    private Step getMockStep(Step step, Pickle fragment) {
        IGherkinDialectProvider dialectProvider = new GherkinDialectProvider(); // Получаем провайдер диалектов
        GherkinDialect dialect = dialectProvider.getDialect(fragment.getLanguage(), null); // Получаем диалект фрагмента
        Location location = step.getLocation(); // Получаем местоположение шага
        return new CustomStep(
                step.getId(),
                String.format("ФРАГМЕНТ \"%s\"", fragment.getName()), // Формируем текст шага
                new ArrayList<>(),
                Object.class,
                dialect,
                step.getPreviousGivenWhenThenKeyword(),
                new Location(location.getLine(), location.getColumn()), // Устанавливаем местоположение
                step.getKeyword()); // Устанавливаем ключевое слово
    }

    /**
     * Получает имя фрагмента из шага.
     *
     * @param step Шаг для получения имени фрагмента.
     * @return Имя фрагмента, если найдено, иначе null.
     */
    private String getFragmentName(Step step) {
        return getMatchValueByGroupNumber(step.getText(), REGEX_FRAGMENT, 1); // Получаем имя фрагмента
    }

    /**
     * Заменяет шаги сценария на шаги фрагмента.
     *
     * @param scenarioStep Шаг сценария, который заменяется.
     * @param fragmentsSteps Шаги фрагмента.
     * @param language Язык сценария.
     * @param scenario Сценарий, в котором происходит замена.
     * @return Список замененных шагов.
     */
    private List<Step> replaceSteps(Step scenarioStep, List<Step> fragmentsSteps, String language, Pickle scenario) {
        DataTableArgument argument = (DataTableArgument) scenarioStep.getArgument(); // Получаем аргумент шага
        List<Step> replacementSteps = new ArrayList<>(); // Список для хранения замененных шагов

        if (argument != null) {
            Class argumentType = Object.class; // Тип аргумента
            List<List<String>> lines = argument.cells(); // Получаем строки из аргумента
            checkArguments(lines, scenario); // Проверяем аргументы
            for (Step fragmentStep : fragmentsSteps) {
                List<List<String>> replaceFragmentLines = new ArrayList<>(); // Список для хранения замененных строк
                if (fragmentStep.getArgument() instanceof DataTableArgument) { // Если аргумент - это таблица
                    argumentType = DataTableArgument.class; // Устанавливаем тип аргумента
                    DataTableArgument fragmentStepArgument = (DataTableArgument) fragmentStep.getArgument(); // Получаем аргумент фрагмента
                    if (fragmentStepArgument != null) {
                        for (List<String> fragmentLines : fragmentStepArgument.cells()) {
                            for (List<String> line : lines) {
                                String regex = String.format(REGEX_VALUE, line.get(0)); // Формируем регулярное выражение
                                fragmentLines = fragmentLines.stream().map(p -> p.replace(regex, line.get(1))).collect(Collectors.toList()); // Заменяем значения
                            }
                            StringBuilder values = new StringBuilder();
                            for (String fragmentLine : fragmentLines) {
                                if (getMatch(fragmentLine, REGEX_EXAMPLE)) {
                                    values.append(getMatchValueByGroupNumber(fragmentLine, REGEX_EXAMPLE, 1)).append(" "); // Получаем значения для проверки
                                }
                            }
                            if (values.length() != 0) {
                                assertion.fail(
                                        String.format(NOT_FOUND_VARS_FOR_DYNAMIC_FRAGMENTS,
                                                scenario.getName(),
                                                fragmentStep.getText(),
                                                values.toString())); // Вызываем ошибку, если значения не найдены
                            }
                            replaceFragmentLines.add(fragmentLines); // Добавляем замененные строки
                        }
                    }
                } else if (fragmentStep.getArgument() instanceof DocStringArgument) { // Если аргумент - это DocStringArgument
                    argumentType = DocStringArgument.class; // Устанавливаем тип аргумента
                    DocStringArgument fragmentStepArgument = (DocStringArgument) fragmentStep.getArgument(); // Получаем аргумент фрагмента
                    if (fragmentStepArgument != null) {
                        String content = fragmentStepArgument.getContent(); // Получаем содержимое аргумента
                        for (List<String> line : lines) {
                            String regex = String.format(REGEX_VALUE, line.get(0)); // Формируем регулярное выражение
                            content = content.replace(regex, line.get(1)); // Заменяем значения
                        }
                        checkVarsForDynamicFragments(content, scenario, fragmentStep); // Проверяем переменные
                        replaceFragmentLines.add(Collections.singletonList(content)); // Добавляем замененные строки
                    }
                }

                // Замена в текстовке шага
                String replaceValue = fragmentStep.getText(); // Получаем текст шага
                for (List<String> line : lines) {
                    String regex = String.format(REGEX_VALUE, line.get(0)); // Формируем регулярное выражение
                    if (getMatch(fragmentStep.getText(), regex)) {
                        replaceValue = replaceValue.replace(regex, line.get(1)); // Заменяем значения
                    }
                }
                checkVarsForDynamicFragments(replaceValue, scenario, fragmentStep); // Проверяем переменные

                IGherkinDialectProvider dialectProvider = new GherkinDialectProvider(); // Получаем провайдер диалектов
                GherkinDialect dialect = dialectProvider.getDialect(language, null); // Получаем диалект
                Location location = fragmentStep.getLocation(); // Получаем местоположение шага
                Step replaceStep = new CustomStep(
                        fragmentStep.getId(),
                        replaceValue, // Устанавливаем текст замененного шага
                        replaceFragmentLines, // Устанавливаем замененные строки
                        argumentType, // Устанавливаем тип аргумента
                        dialect, // Устанавливаем диалект
                        fragmentStep.getPreviousGivenWhenThenKeyword(),
                        new Location(location.getLine(), location.getColumn()), // Устанавливаем местоположение
                        fragmentStep.getKeyword()); // Устанавливаем ключевое слово
                replacementSteps.add(replaceStep); // Добавляем замененный шаг
            }

            return replacementSteps; // Возвращаем список замененных шагов
        } else {
            return fragmentsSteps; // Если аргумент отсутствует, возвращаем шаги фрагмента
        }
    }

    /**
     * Проверяет аргументы на соответствие.
     *
     * @param lines Список строк аргументов.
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
     * @param value Значение для проверки.
     * @param scenario Сценарий для проверки.
     * @param fragmentStep Шаг фрагмента для проверки.
     */
    private void checkVarsForDynamicFragments(String value, Pickle scenario, Step fragmentStep) {
        if (getMatch(value, REGEX_EXAMPLE)) {
            assertion.fail(
                    String.format(NOT_FOUND_VARS_FOR_DYNAMIC_FRAGMENTS,
                            scenario.getName(),
                            fragmentStep.getText(),
                            getMatchValueByGroupNumber(value, REGEX_EXAMPLE, 1))); // Вызываем ошибку, если найдены переменные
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
        String separator = System.getProperty("file.separator"); // Получаем разделитель файловой системы
        if (!System.getProperty("base.dir", "").isEmpty()) {
            pathBuilder.append(System.getProperty("base.dir")); // Если задан базовый путь, добавляем его
        } else {
            pathBuilder.append(System.getProperty("user.dir")); // Иначе добавляем текущую директорию
        }
        for (String packageName : packages) {
            if (pathBuilder.toString().endsWith(separator)) {
                pathBuilder.append(packageName); // Добавляем имя пакета
            } else {
                pathBuilder.append(separator).append(packageName); // Добавляем разделитель и имя пакета
            }
        }

        return pathBuilder; // Возвращаем полный путь
    }
}