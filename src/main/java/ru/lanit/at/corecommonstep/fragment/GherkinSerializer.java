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
 * Класс GherkinSerializer отвечает за сериализацию и десериализацию 
 * фича-файлов в формате Gherkin.
 */
public class GherkinSerializer {

    public static final String DATA_TAG = "@data=$";
    private static final String NL = "\n";
    private static final String SPACE = " ";
    private StringBuilder builder;
    private Assertion assertion;

    /**
     * Конструктор класса GherkinSerializer.
     * Инициализирует StringBuilder для построения Gherkin-строк.
     */
    public GherkinSerializer() {
        builder = new StringBuilder();
    }

    /**
     * Метод для повторной сериализации списка фича-файлов.
     *
     * @param cucumberFeatures Список фича-файлов для сериализации.
     * @param assertion Объект Assertion для проверки условий.
     * @return Список сериализованных фича-файлов.
     */
    public List<Feature> reserializeFeatures(List<Feature> cucumberFeatures, Assertion assertion) {
        this.assertion = assertion;
        FeatureParser featureParser = new FeatureParser(() -> UUID.randomUUID());
        List<Feature> parsedFeatures = new ArrayList<>();
        
        // Обработка каждого фича-файла
        cucumberFeatures.forEach(cucumberFeature -> {
            builder = new StringBuilder();
            List<Pickle> pickles = cucumberFeature.getPickles();
            if (pickles.size() > 0) {
                builder.append("#language: " + pickles.get(0).getLanguage());
            } else {
                this.assertion.fail(String.format("\nПроверьте синтаксис фича-файла!:\n%s\n", cucumberFeature.getUri()));
            }
            nl(1);
            Optional<String> featureKeyword = cucumberFeature.getKeyword();
            Optional<String> featureName = cucumberFeature.getName();
            if (featureKeyword.isPresent()) {
                builder.append(featureKeyword.get()).append(":").append(SPACE);
            } else {
                this.assertion.fail("\"Нет кейворда Функционал!\"");
            }

            featureName.ifPresent(name -> builder.append(name));
            nl(1);
            // Построение сценариев из Pickle
            pickles.forEach(this::buildScenario);

            Resource gherkinResource = new GherkinResource(builder.toString(), cucumberFeature.getUri());
            Optional<Feature> feature = featureParser.parseResource(gherkinResource);
            feature.ifPresent(parsedFeatures::add);
        });

        return parsedFeatures;
    }

    /**
     * Метод для построения сценария из объекта Pickle.
     *
     * @param pickle Объект Pickle, представляющий сценарий.
     */
    private void buildScenario(Pickle pickle) {
        buildScenarioTags(pickle);

        tab(1);
        builder.append(pickle.getKeyword()).append(":").append(SPACE).append(pickle.getName());
        nl(1);

        // Фильтрация тегов данных
        List<String> dataTags = pickle.getTags().stream().filter(p -> p.startsWith(DATA_TAG)).collect(Collectors.toList());
        if (!dataTags.isEmpty() && dataTags.size() > 1) {
            assertion.fail(String.format("Есть два тега '%s' в сценарии '%s'. Необходимо указать только один тег для данных!\n", dataTags.toString(), pickle.getName()));
        }

        // Обработка шагов сценария в зависимости от наличия тегов данных
        if (!dataTags.isEmpty()) {
            pickle.getSteps().forEach(step -> buildStep(step, dataTags.get(0), pickle));
        } else {
            pickle.getSteps().forEach(step -> buildStep(step, null, pickle));
        }
    }

    /**
     * Метод для построения тегов сценария.
     *
     * @param scenarioDefinition Объект Pickle, представляющий сценарий.
     */
    private void buildScenarioTags(Pickle scenarioDefinition) {
        List<String> tags = scenarioDefinition.getTags();
        if (!tags.isEmpty()) {
            // Удаление тегов данных из списка тегов
            tags = tags.stream().filter(p -> !p.startsWith(DATA_TAG)).collect(Collectors.toList());
            tab(1);
            tags.forEach(tag -> builder.append(tag).append(SPACE));
            nl(1);
        }
    }

    /**
     * Метод для построения шага сценария.
     *
     * @param step Шаг сценария.
     * @param dataTag Тег данных, если он есть.
     * @param scenario Объект Pickle, представляющий сценарий.
     */
    private void buildStep(Step step, String dataTag, Pickle scenario) {
        tab(2);
        builder.append(step.getKeyword()).append(SPACE).append(step.getText());
        if (step.getArgument() != null) {
            nl(1);
            // Обработка аргументов шага
            if (step.getArgument() instanceof DataTableArgument) {
                DataTableArgument table = (DataTableArgument) step.getArgument();
                table.cells().forEach(tableRow -> buildTableRow(tableRow, dataTag, scenario));
            } else if (step.getArgument() instanceof DocStringArgument) {
                tab(2);
                builder.append("\"\"\"");
                nl(1);
                DocStringArgument docString = (DocStringArgument) step.getArgument();
                tab(2);
                builder.append(docString.getContent());
                nl(1);
                tab(2);
                builder.append("\"\"\"");
                nl(1);
            }

        } else {
            builder.append("\n");
        }
    }

    /**
     * Метод для построения строки таблицы из ячеек.
     *
     * @param tableRow Строка таблицы.
     * @param dataTag Тег данных, если он есть.
     * @param scenario Объект Pickle, представляющий сценарий.
     */
    private void buildTableRow(List<String> tableRow, String dataTag, Pickle scenario) {
        List<String> collect = tableRow.stream()
                .map(tableCell -> tableCell.replaceAll("\\|", "\\\\|"))
                .collect(Collectors.toList());
        tab(2);
        space(2);
        builder.append("|").append(String.join("|", collect)).append("|");
        nl(1);
    }

    /**
     * Метод для добавления пробелов.
     *
     * @param count Количество пробелов для добавления.
     */
    private void space(int count) {
        appendTimes(SPACE, count);
    }

    /**
     * Метод для добавления новой строки.
     *
     * @param count Количество новых строк для добавления.
     */
    private void nl(int count) {
        appendTimes(NL, count);
    }

    /**
     * Метод для добавления табуляции.
     *
     * @param count Количество уровней табуляции.
     */
    private void tab(int count) {
        appendTimes(SPACE, count * 2);
    }

    /**
     * Метод для добавления строки заданное количество раз.
     *
     * @param source Строка для добавления.
     * @param times Количество раз для добавления.
     */
    private void appendTimes(String source, int times) {
        for (int i = 0; i < times; i++) {
            builder.append(source);
        }
    }
}