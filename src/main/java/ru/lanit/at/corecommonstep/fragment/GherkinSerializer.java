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
 * Класс GherkinSerializer отвечает за сериализацию и десериализацию Gherkin-файлов.
 */
public class GherkinSerializer {

    public static final String DATA_TAG = "@data=$"; // Тег данных для сценариев
    private static final String NL = "\n"; // Символ новой строки
    private static final String SPACE = " "; // Пробел
    private StringBuilder builder; // Строитель строк для формирования Gherkin-формата
    private Assertion assertion; // Объект для выполнения утверждений

    /**
     * Конструктор класса GherkinSerializer.
     * Инициализирует StringBuilder для построения Gherkin-строк.
     */
    public GherkinSerializer() {
        builder = new StringBuilder();
    }

    /**
     * Метод для повторной сериализации списка Gherkin-фич.
     *
     * @param cucumberFeatures Список исходных Gherkin-фич.
     * @param assertion Объект для выполнения утверждений.
     * @return Список сериализованных Gherkin-фич.
     */
    public List<Feature> reserializeFeatures(List<Feature> cucumberFeatures, Assertion assertion) {
        this.assertion = assertion; // Устанавливаем объект утверждений
        FeatureParser featureParser = new FeatureParser(() -> UUID.randomUUID()); // Парсер для Gherkin-фич
        List<Feature> parsedFeatures = new ArrayList<>(); // Список для хранения сериализованных фич
        cucumberFeatures.forEach(cucumberFeature -> {
            builder = new StringBuilder(); // Инициализация строителя для каждой фичи
            List<Pickle> pickles = cucumberFeature.getPickles(); // Получаем сценарии из фичи
            if (pickles.size() > 0) {
                builder.append("#language: " + pickles.get(0).getLanguage()); // Добавляем язык сценария
            } else {
                this.assertion.fail(String.format("\nПроверьте синтаксис фича-файла!:\n%s\n", cucumberFeature.getUri())); // Ошибка при отсутствии сценариев
            }
            nl(1); // Добавляем новую строку
            Optional<String> featureKeyword = cucumberFeature.getKeyword(); // Получаем ключевое слово фичи
            Optional<String> featureName = cucumberFeature.getName(); // Получаем имя фичи
            if (featureKeyword.isPresent()) {
                builder.append(featureKeyword.get()).append(":").append(SPACE); // Добавляем ключевое слово
            } else {
                this.assertion.fail("\"Нет кейворда Функционал!\""); // Ошибка при отсутствии ключевого слова
            }

            featureName.ifPresent(name -> builder.append(name)); // Добавляем имя фичи
            nl(1); // Добавляем новую строку
            pickles.forEach(this::buildScenario); // Обрабатываем каждый сценарий

            Resource gherkinResource = new GherkinResource(builder.toString(), cucumberFeature.getUri()); // Создаем ресурс Gherkin
            Optional<Feature> feature = featureParser.parseResource(gherkinResource); // Парсим ресурс
            feature.ifPresent(parsedFeatures::add); // Добавляем распарсенную фичу в список
        });

        return parsedFeatures; // Возвращаем список сериализованных фич
    }

    /**
     * Метод для построения сценария из Pickle.
     *
     * @param pickle Сценарий в формате Pickle.
     */
    private void buildScenario(Pickle pickle) {
        buildScenarioTags(pickle); // Строим теги сценария

        tab(1); // Увеличиваем отступ
        builder.append(pickle.getKeyword()).append(":").append(SPACE).append(pickle.getName()); // Добавляем ключевое слово и имя сценария
        nl(1); // Добавляем новую строку

        List<String> dataTags = pickle.getTags().stream().filter(p -> p.startsWith(DATA_TAG)).collect(Collectors.toList()); // Получаем теги данных
        if (!dataTags.isEmpty() && dataTags.size() > 1) {
            assertion.fail(String.format("Есть два тега '%s' в сценарии '%s'. Необходимо указать только один тег для данных!\n", dataTags.toString(), pickle.getName())); // Ошибка при наличии нескольких тегов данных
        }

        if (!dataTags.isEmpty()) {
            pickle.getSteps().forEach(step -> buildStep(step, dataTags.get(0), pickle)); // Обрабатываем шаги с тегом данных
        } else {
            pickle.getSteps().forEach(step -> buildStep(step, null, pickle)); // Обрабатываем шаги без тега данных
        }
    }

    /**
     * Метод для построения тегов сценария.
     *
     * @param scenarioDefinition Определение сценария.
     */
    private void buildScenarioTags(Pickle scenarioDefinition) {
        List<String> tags = scenarioDefinition.getTags(); // Получаем теги сценария
        if (!tags.isEmpty()) {
            tags = tags.stream().filter(p -> !p.startsWith(DATA_TAG)).collect(Collectors.toList()); // Фильтруем теги данных
            tab(1); // Увеличиваем отступ
            tags.forEach(tag -> builder.append(tag).append(SPACE)); // Добавляем теги в строку
            nl(1); // Добавляем новую строку
        }
    }

    /**
     * Метод для построения шага сценария.
     *
     * @param step Шаг сценария.
     * @param dataTag Тег данных, если есть.
     * @param scenario Сценарий, к которому принадлежит шаг.
     */
    private void buildStep(Step step, String dataTag, Pickle scenario) {
        tab(2); // Увеличиваем отступ
        builder.append(step.getKeyword()).append(SPACE).append(step.getText()); // Добавляем ключевое слово и текст шага
        if (step.getArgument() != null) { // Если есть аргумент шага
            nl(1); // Добавляем новую строку
            if (step.getArgument() instanceof DataTableArgument) { // Если аргумент — таблица данных
                DataTableArgument table = (DataTableArgument) step.getArgument(); // Приводим аргумент к типу DataTableArgument
                table.cells().forEach(tableRow -> buildTableRow(tableRow, dataTag, scenario)); // Обрабатываем строки таблицы
            } else if (step.getArgument() instanceof DocStringArgument) { // Если аргумент — DocString
                tab(2); // Увеличиваем отступ
                builder.append("\"\"\""); // Начало DocString
                nl(1); // Добавляем новую строку
                DocStringArgument docString = (DocStringArgument) step.getArgument(); // Приводим аргумент к типу DocStringArgument
                tab(2); // Увеличиваем отступ
                builder.append(docString.getContent()); // Добавляем содержимое DocString
                nl(1); // Добавляем новую строку
                tab(2); // Увеличиваем отступ
                builder.append("\"\"\""); // Конец DocString
                nl(1); // Добавляем новую строку
            }

        } else {
            builder.append("\n"); // Добавляем новую строку, если аргумента нет
        }
    }

    /**
     * Метод для построения строки таблицы.
     *
     * @param tableRow Строка таблицы.
     * @param dataTag Тег данных, если есть.
     * @param scenario Сценарий, к которому принадлежит строка таблицы.
     */
    private void buildTableRow(List<String> tableRow, String dataTag, Pickle scenario) {
        List<String> collect = tableRow.stream()
                .map(tableCell -> tableCell.replaceAll("\\|", "\\\\|")) // Экранируем символы '|' в ячейках таблицы
                .collect(Collectors.toList());
        tab(2); // Увеличиваем отступ
        space(2); // Добавляем пробелы перед строкой таблицы
        builder.append("|").append(String.join("|", collect)).append("|"); // Добавляем строку таблицы
        nl(1); // Добавляем новую строку
    }

    /**
     * Метод для добавления пробелов.
     *
     * @param count Количество пробелов для добавления.
     */
    private void space(int count) {
        appendTimes(SPACE, count); // Добавляем пробелы
    }

    /**
     * Метод для добавления новой строки.
     *
     * @param count Количество новых строк для добавления.
     */
    private void nl(int count) {
        appendTimes(NL, count); // Добавляем новые строки
    }

    /**
     * Метод для добавления табуляции.
     *
     * @param count Количество табуляций для добавления.
     */
    private void tab(int count) {
        appendTimes(SPACE, count * 2); // Добавляем табуляцию
    }

    /**
     * Метод для добавления строки несколько раз.
     *
     * @param source Исходная строка для добавления.
     * @param times Количество раз, сколько нужно добавить строку.
     */
    private void appendTimes(String source, int times) {
        for (int i = 0; i < times; i++) {
            builder.append(source); // Добавляем строку
        }
    }
}