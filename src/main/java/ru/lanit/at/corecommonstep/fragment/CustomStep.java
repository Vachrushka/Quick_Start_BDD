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
 * Реализует интерфейс Step и содержит информацию о шаге, 
 * включая его тип, текст и аргументы.
 */
public class CustomStep implements Step {

    private final Argument argument; // Аргумент, связанный с шагом
    private final String keyWord; // Ключевое слово, определяющее тип шага
    private final StepType stepType; // Тип шага (Given, When, Then и т.д.)
    private final String previousGwtKeyWord; // Предыдущее ключевое слово (если есть)
    private final Location location; // Местоположение шага в исходном файле
    private final String id; // Уникальный идентификатор шага
    private final String text; // Текст шага

    /**
     * Конструктор для создания экземпляра CustomStep.
     *
     * @param id уникальный идентификатор шага
     * @param text текст шага
     * @param argument список аргументов, связанных с шагом
     * @param argumentType тип аргумента
     * @param dialect диалект Gherkin, используемый в тестах
     * @param previousGwtKeyWord предыдущее ключевое слово (если есть)
     * @param location местоположение шага в исходном файле
     * @param keyword ключевое слово, определяющее тип шага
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
     * Извлекает аргумент из списка аргументов на основе его типа.
     *
     * @param argument список аргументов
     * @param argumentType тип аргумента
     * @param location местоположение шага в исходном файле
     * @return объект Argument, представляющий аргумент шага
     * @throws IllegalStateException если тип аргумента не поддерживается
     */
    private static Argument extractArgument(List<List<String>> argument, Class argumentType, Location location) {
        if (!argument.isEmpty()) {
            if (DataTableArgument.class.equals(argumentType)) {
                // Создание аргумента типа DataTable
                return new CustomGherkinMessagesDataTableArgument(argument, location.getLine() + 1);
            } else if (DocStringArgument.class.equals(argumentType)) {
                // Создание аргумента типа DocString
                return new CustomGherkinMessagesDocStringArgument(argument.get(0).get(0), "", "", location.getLine() + 1);
            }
            throw new IllegalStateException(String.format("Неожиданный тип значения: %s.\n", argumentType.getName()));
        }
        return null; // Возвращаем null, если аргументы отсутствуют
    }

    /**
     * Извлекает тип шага на основе ключевого слова и диалекта Gherkin.
     *
     * @param keyWord ключевое слово, определяющее тип шага
     * @param dialect диалект Gherkin, используемый в тестах
     * @return тип шага (StepType)
     * @throws IllegalStateException если ключевое слово не соответствует ни одному из известных типов
     */
    private static StepType extractKeyWordType(String keyWord, GherkinDialect dialect) {
        if (StepType.isAstrix(keyWord)) {
            return StepType.OTHER; // Если ключевое слово - "*", возвращаем тип OTHER
        }
        if (dialect.getGivenKeywords().contains(keyWord)) {
            return StepType.GIVEN; // Если ключевое слово - "Given"
        }
        if (dialect.getWhenKeywords().contains(keyWord)) {
            return StepType.WHEN; // Если ключевое слово - "When"
        }
        if (dialect.getThenKeywords().contains(keyWord)) {
            return StepType.THEN; // Если ключевое слово - "Then"
        }
        if (dialect.getAndKeywords().contains(keyWord)) {
            return StepType.AND; // Если ключевое слово - "And"
        }
        if (dialect.getButKeywords().contains(keyWord)) {
            return StepType.BUT; // Если ключевое слово - "But"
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
        return id; // Возвращает уникальный идентификатор шага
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
        return location.getLine(); // Возвращает номер строки, где расположен шаг
    }

    @Override
    public Location getLocation() {
        return new Location(location.getLine(), location.getColumn()); // Возвращает местоположение шага
    }
}