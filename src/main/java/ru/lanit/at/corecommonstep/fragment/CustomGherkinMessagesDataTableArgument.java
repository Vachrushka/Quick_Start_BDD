package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.gherkin.DataTableArgument;

import java.util.List;

/* пришлось написать свою реализацию класса io.cucumber.core.gherkin.messages.GherkinMessagesDataTableArgument */

/**
 * Класс, представляющий собой пользовательскую реализацию аргумента таблицы данных Gherkin.
 * Реализует интерфейс DataTableArgument и предоставляет доступ к ячейкам таблицы и номеру строки.
 */
public class CustomGherkinMessagesDataTableArgument implements DataTableArgument {

    private List<List<String>> cells; // Список ячеек таблицы данных
    private int line; // Номер строки таблицы данных

    /**
     * Конструктор класса CustomGherkinMessagesDataTableArgument.
     *
     * @param cells Список ячеек таблицы данных.
     * @param line  Номер строки таблицы данных.
     */
    public CustomGherkinMessagesDataTableArgument(List<List<String>> cells, int line) {
        this.cells = cells;
        this.line = line;
    }

    /**
     * Получает ячейки таблицы данных.
     *
     * @return Список ячеек таблицы данных.
     */
    @Override
    public List<List<String>> cells() {
        return cells;
    }

    /**
     * Получает номер строки таблицы данных.
     *
     * @return Номер строки таблицы данных.
     */
    @Override
    public int getLine() {
        return line;
    }
}