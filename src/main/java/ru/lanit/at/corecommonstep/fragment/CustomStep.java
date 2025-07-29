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
 * Класс, представляющий пользовательский шаг в Cucumber.
 * Реализует интерфейс Step и содержит информацию о шаге, включая его тип, текст и аргументы.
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
     * @param argument список аргументов шага
     * @param argumentType тип аргумента
     * @param dialect диалект Gherkin
     * @param previousGwtKeyWord предыдущее ключевое слово
     * @param location местоположение шага
     * @param keyword ключевое слово шага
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
        this.id = id; // Инициализация уникального идентификатора
        this.text = text; // Инициализация текста шага
        this.argument = extractArgument(argument, argumentType, location); // Извлечение аргумента
        this.keyWord = keyword; // Инициализация ключевого слова
        this.stepType = extractKeyWordType(keyWord, dialect); // Определение типа шага
        this.previousGwtKeyWord = previousGwtKeyWord; // Инициализация предыдущего ключевого слова
        this.location = location; // Инициализация местоположения
    }

    /**
     * Извлекает аргумент шага в зависимости от типа аргумента.
     *
     * @param argument список аргументов
     * @param argumentType тип аргумента
     * @param location местоположение шага
     * @return аргумент шага
     * @throws IllegalStateException если тип аргумента не поддерживается
     */
    private static Argument extractArgument(List<List<String>> argument, Class argumentType, Location location) {
        if (!argument.isEmpty()) { // Проверка на наличие аргументов
            if (DataTableArgument.class.equals(argumentType)) { // Если тип аргумента - таблица данных
                return new CustomGherkinMessagesDataTableArgument(argument, location.getLine() + 1);
            } else if (DocStringArgument.class.equals(argumentType)) { // Если тип аргумента - DocString
                return new CustomGherkinMessagesDocStringArgument(argument.get(0).get(0), "", "", location.getLine() + 1);
            }
            throw new IllegalStateException(String.format("Неожиданный тип значения: %s.\n", argumentType.getName())); // Исключение для неподдерживаемого типа
        }
        return null; // Возврат null, если аргументы отсутствуют
    }

    /**
     * Извлекает тип шага на основе ключевого слова и диалекта.
     *
     * @param keyWord ключевое слово шага
     * @param dialect диалект Gherkin
     * @return тип шага
     * @throws IllegalStateException если ключевое слово не соответствует ни одному из типов
     */
    private static StepType extractKeyWordType(String keyWord, GherkinDialect dialect) {
        if (StepType.isAstrix(keyWord)) { // Проверка на специальное ключевое слово
            return StepType.OTHER; // Возврат типа OTHER для специального ключевого слова
        }
        if (dialect.getGivenKeywords().contains(keyWord)) { // Проверка на ключевое слово Given
            return StepType.GIVEN;
        }
        if (dialect.getWhenKeywords().contains(keyWord)) { // Проверка на ключевое слово When
            return StepType.WHEN;
        }
        if (dialect.getThenKeywords().contains(keyWord)) { // Проверка на ключевое слово Then
            return StepType.THEN;
        }
        if (dialect.getAndKeywords().contains(keyWord)) { // Проверка на ключевое слово And
            return StepType.AND;
        }
        if (dialect.getButKeywords().contains(keyWord)) { // Проверка на ключевое слово But
            return StepType.BUT;
        }
        throw new IllegalStateException("Keyword " + keyWord + " was neither given, when, then, and, but nor *"); // Исключение для неподдерживаемого ключевого слова
    }

    @Override
    public StepType getType() {
        return stepType; // Возврат типа шага
    }

    @Override
    public String getPreviousGivenWhenThenKeyword() {
        return previousGwtKeyWord; // Возврат предыдущего ключевого слова
    }

    @Override
    public String getId() {
        return id; // Возврат уникального идентификатора
    }

    @Override
    public Argument getArgument() {
        return argument; // Возврат аргумента шага
    }

    @Override
    public String getKeyword() {
        return keyWord; // Возврат ключевого слова
    }

    @Override
    public String getText() {
        return text; // Возврат текста шага
    }

    @Override
    public int getLine() {
        return location.getLine(); // Возврат номера строки шага
    }

    @Override
    public Location getLocation() {
        return new Location(location.getLine(), location.getColumn()); // Возврат местоположения шага
    }
}