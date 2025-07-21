package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.gherkin.Argument;
import io.cucumber.core.gherkin.Step;
import io.cucumber.core.gherkin.StepType;
import io.cucumber.gherkin.GherkinDialect;
import io.cucumber.plugin.event.DataTableArgument;
import io.cucumber.plugin.event.DocStringArgument;
import io.cucumber.plugin.event.Location;

import java.util.List;

/**
 * Класс, представляющий пользовательский шаг в тестах Cucumber.
 * Реализует интерфейс Step и содержит информацию о шаге, включая его текст, тип и аргументы.
 */
public class CustomStep implements Step {

    private final Argument argument; // Аргумент шага
    private final String keyWord; // Ключевое слово шага
    private final StepType stepType; // Тип шага
    private final String previousGwtKeyWord; // Предыдущее ключевое слово (Given/When/Then)
    private final Location location; // Местоположение шага в исходном файле
    private final String id; // Идентификатор шага
    private final String text; // Текст шага

    /**
     * Конструктор для создания экземпляра CustomStep.
     *
     * @param id              Идентификатор шага.
     * @param text            Текст шага.
     * @param argument        Аргументы шага в виде списка списков строк.
     * @param argumentType    Тип аргумента (DataTableArgument или DocStringArgument).
     * @param dialect         Диалект Gherkin, используемый в тестах.
     * @param previousGwtKeyWord Предыдущее ключевое слово (Given/When/Then).
     * @param location        Местоположение шага в исходном файле.
     * @param keyword         Ключевое слово шага.
     */
    public CustomStep(
            String id,
            String text,
            List<List<String>> argument,
            Class argumentType,
            GherkinDialect dialect,
            String previousGwtKeyWord,
            Location location,
            String keyword
    ) {
        this.id = id;
        this.text = text;
        this.argument = extractArgument(argument, argumentType, location);
        this.keyWord = keyword;
        this.stepType = extractKeyWordType(keyWord, dialect);
        this.previousGwtKeyWord = previousGwtKeyWord;
        this.location = location;
    }

    /**
     * Извлекает аргумент шага в зависимости от его типа.
     *
     * @param argument     Аргументы шага в виде списка списков строк.
     * @param argumentType Тип аргумента (DataTableArgument или DocStringArgument).
     * @param location     Местоположение шага в исходном файле.
     * @return Аргумент шага в виде объекта Argument.
     * @throws IllegalStateException если тип аргумента не соответствует ожидаемым.
     */
    private static Argument extractArgument(List<List<String>> argument, Class argumentType, Location location) {
        if (!argument.isEmpty()) {
            if (DataTableArgument.class.equals(argumentType)) {
                return new CustomGherkinMessagesDataTableArgument(argument, location.getLine() + 1);
            } else if (DocStringArgument.class.equals(argumentType)) {
                return new CustomGherkinMessagesDocStringArgument(argument.get(0).get(0), "", "", location.getLine() + 1);
            }
            throw new IllegalStateException(String.format("Неожиданный тип значения: %s.\n", argumentType.getName()));
        }
        return null; // Если аргументы отсутствуют, возвращаем null
    }

    /**
     * Извлекает тип шага на основе ключевого слова и диалекта Gherkin.
     *
     * @param keyWord Ключевое слово шага.
     * @param dialect  Диалект Gherkin, используемый в тестах.
     * @return Тип шага (StepType).
     * @throws IllegalStateException если ключевое слово не соответствует ни одному из известных типов.
     */
    private static StepType extractKeyWordType(String keyWord, GherkinDialect dialect) {
        if (StepType.isAstrix(keyWord)) {
            return StepType.OTHER; // Если ключевое слово - '*', возвращаем тип OTHER
        }
        if (dialect.getGivenKeywords().contains(keyWord)) {
            return StepType.GIVEN; // Если ключевое слово - Given, возвращаем тип GIVEN
        }
        if (dialect.getWhenKeywords().contains(keyWord)) {
            return StepType.WHEN; // Если ключевое слово - When, возвращаем тип WHEN
        }
        if (dialect.getThenKeywords().contains(keyWord)) {
            return StepType.THEN; // Если ключевое слово - Then, возвращаем тип THEN
        }
        if (dialect.getAndKeywords().contains(keyWord)) {
            return StepType.AND; // Если ключевое слово - And, возвращаем тип AND
        }
        if (dialect.getButKeywords().contains(keyWord)) {
            return StepType.BUT; // Если ключевое слово - But, возвращаем тип BUT
        }
        throw new IllegalStateException("Keyword " + keyWord + " was neither given, when, then, and, but nor *");
    }

    @Override
    public StepType getType() {
        return stepType; // Возвращает тип шага
    }

    @Override
    public String getPreviousGivenWhenThenKeyword() {
        return previousGwtKeyWord; // Возвращает предыдущее ключевое слово
    }

    @Override
    public String getId() {
        return id; // Возвращает идентификатор шага
    }

    @Override
    public Argument getArgument() {
        return argument; // Возвращает аргумент шага
    }

    @Override
    public String getKeyword() {
        return keyWord; // Возвращает ключевое слово шага
    }

    @Override
    public String getText() {
        return text; // Возвращает текст шага
    }

    @Override
    public int getLine() {
        return location.getLine(); // Возвращает номер строки шага
    }

    @Override
    public Location getLocation() {
        return new Location(location.getLine(), location.getColumn()); // Возвращает местоположение шага
    }
}