package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.feature.FeatureParser;
import io.cucumber.core.gherkin.Feature;
import io.cucumber.core.gherkin.Pickle;
import io.cucumber.core.gherkin.Step;
import io.cucumber.core.resource.Resource;
import io.cucumber.plugin.event.DataTableArgument;
import io.cucumber.plugin.event.DocStringArgument;
import org.testng.asserts.Assertion;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Класс GherkinSerializer отвечает за сериализацию Gherkin-файлов.
 */
public class GherkinSerializer {

    public static final String DATA_TAG = "@data=$"; // Тег для данных
    private static final String NL = "\n"; // Символ новой строки
    private static final String SPACE = " "; // Пробел
    private StringBuilder builder; // Строитель строки для сериализации
    private Assertion assertion; // Объект для проверки утверждений

    /**
     * Конструктор класса GherkinSerializer.
     * Инициализирует StringBuilder.
     */
    public GherkinSerializer() {
        builder = new StringBuilder();
    }

    /**
     * Метод для повторной сериализации списка Gherkin-фич.
     *
     * @param cucumberFeatures Список фич для сериализации.
     * @param assertion       Объект для проверки утверждений.
     * @return Список сериализованных фич.
     */
    public List<Feature> reserializeFeatures(List<Feature> cucumberFeatures, Assertion assertion) {
        this.assertion = assertion;
        FeatureParser featureParser = new FeatureParser(() -> UUID.randomUUID());
        List<Feature> parsedFeatures = new ArrayList<>();
        cucumberFeatures.forEach(cucumberFeature -> {
            builder = new StringBuilder(); // Сбрасываем строитель для каждой фичи
            List<Pickle> pickles = cucumberFeature.getPickles();
            if (pickles.size() > 0) {
                builder.append("#language: " + pickles.get(0).getLanguage());
            } else {
                this.assertion.fail(String.format("\nПроверьте синтаксис фича-файла!:\n%s\n", cucumberFeature.getUri()));
            }
            nl(1); // Добавляем новую строку
            Optional<String> featureKeyword = cucumberFeature.getKeyword();
            Optional<String> featureName = cucumberFeature.getName();
            if (featureKeyword.isPresent()) {
                builder.append(featureKeyword.get()).append(":").append(SPACE);
            } else {
                this.assertion.fail("\"Нет кейворда Функционал!\"");
            }

            featureName.ifPresent(name -> builder.append(name)); // Добавляем имя фичи
            nl(1); // Добавляем новую строку
            pickles.forEach(this::buildScenario); // Строим сценарии для каждой пикули

            Resource gherkinResource = new GherkinResource(builder.toString(), cucumberFeature.getUri());
            Optional<Feature> feature = featureParser.parseResource(gherkinResource);
            feature.ifPresent(parsedFeatures::add); // Добавляем сериализованную фичу в список
        });

        return parsedFeatures; // Возвращаем список сериализованных фич
    }

    /**
     * Метод для построения сценария из пикули.
     *
     * @param pickle Пикула, представляющая сценарий.
     */
    private void buildScenario(Pickle pickle) {
        buildScenarioTags(pickle); // Строим теги сценария

        tab(1); // Добавляем отступ
        builder.append(pickle.getKeyword()).append(":").append(SPACE).append(pickle.getName()); // Добавляем ключевое слово и имя сценария
        nl(1); // Добавляем новую строку

        List<String> dataTags = pickle.getTags().stream().filter(p -> p.startsWith(DATA_TAG)).collect(Collectors.toList());
        if (!dataTags.isEmpty() && dataTags.size() > 1) {
            assertion.fail(String.format("Есть два тега '%s' в сценарии '%s'. Необходимо указать только один тег для данных!\n", dataTags.toString(), pickle.getName()));
        }

        // Обрабатываем шаги сценария в зависимости от наличия тегов данных
        if (!dataTags.isEmpty()) {
            pickle.getSteps().forEach(step -> buildStep(step, dataTags.get(0), pickle));
        } else {
            pickle.getSteps().forEach(step -> buildStep(step, null, pickle));
        }
    }

    /**
     * Метод для построения тегов сценария.
     *
     * @param scenarioDefinition Определение сценария.
     */
    private void buildScenarioTags(Pickle scenarioDefinition) {
        List<String> tags = scenarioDefinition.getTags();
        if (!tags.isEmpty()) {
            tags = tags.stream().filter(p -> !p.startsWith(DATA_TAG)).collect(Collectors.toList()); // Фильтруем теги данных
            tab(1); // Добавляем отступ
            tags.forEach(tag -> builder.append(tag).append(SPACE)); // Добавляем теги в строитель
            nl(1); // Добавляем новую строку
        }
    }

    /**
     * Метод для построения шага сценария.
     *
     * @param step     Шаг сценария.
     * @param dataTag  Тег данных, если он есть.
     * @param scenario Сценарий, к которому относится шаг.
     */
    private void buildStep(Step step, String dataTag, Pickle scenario) {
        tab(2); // Добавляем отступ
        builder.append(step.getKeyword()).append(SPACE).append(step.getText()); // Добавляем ключевое слово и текст шага
        if (step.getArgument() != null) {
            nl(1); // Добавляем новую строку
            // Обрабатываем аргумент шага
            if (step.getArgument() instanceof DataTableArgument) {
                DataTableArgument table = (DataTableArgument) step.getArgument();
                table.cells().forEach(tableRow -> buildTableRow(tableRow, dataTag, scenario)); // Строим строки таблицы
            } else if (step.getArgument() instanceof DocStringArgument) {
                tab(2); // Добавляем отступ
                builder.append("\"\"\""); // Начало DocString
                nl(1); // Добавляем новую строку
                DocStringArgument docString = (DocStringArgument) step.getArgument();
                tab(2); // Добавляем отступ
                builder.append(docString.getContent()); // Добавляем содержимое DocString
                nl(1); // Добавляем новую строку
                tab(2); // Добавляем отступ
                builder.append("\"\"\""); // Конец DocString
                nl(1); // Добавляем новую строку
            }

        } else {
            builder.append("\n"); // Если аргумента нет, просто добавляем новую строку
        }
    }

    /**
     * Метод для построения строки таблицы.
     *
     * @param tableRow Строка таблицы.
     * @param dataTag  Тег данных, если он есть.
     * @param scenario Сценарий, к которому относится строка таблицы.
     */
    private void buildTableRow(List<String> tableRow, String dataTag, Pickle scenario) {
        List<String> collect = tableRow.stream()
                .map(tableCell -> tableCell.replaceAll("\\|", "\\\\|")) // Экранируем символы '|'
                .collect(Collectors.toList());
        tab(2); // Добавляем отступ
        space(2); // Добавляем пробелы
        builder.append("|").append(String.join("|", collect)).append("|"); // Добавляем строку таблицы в строитель
        nl(1); // Добавляем новую строку
    }

    /**
     * Метод для добавления пробелов.
     *
     * @param count Количество пробелов для добавления.
     */
    private void space(int count) {
        appendTimes(SPACE, count); // Вызываем метод для добавления пробелов
    }

    /**
     * Метод для добавления новых строк.
     *
     * @param count Количество новых строк для добавления.
     */
    private void nl(int count) {
        appendTimes(NL, count); // Вызываем метод для добавления новых строк
    }

    /**
     * Метод для добавления табуляции.
     *
     * @param count Количество уровней табуляции для добавления.
     */
    private void tab(int count) {
        appendTimes(SPACE, count * 2); // Вызываем метод для добавления табуляции
    }

    /**
     * Метод для добавления строки заданное количество раз.
     *
     * @param source Исходная строка для добавления.
     * @param times  Количество раз, сколько нужно добавить строку.
     */
    private void appendTimes(String source, int times) {
        for (int i = 0; i < times; i++) {
            builder.append(source); // Добавляем строку в строитель
        }
    }