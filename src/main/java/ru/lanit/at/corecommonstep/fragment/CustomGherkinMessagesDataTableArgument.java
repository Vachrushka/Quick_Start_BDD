package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.gherkin.DataTableArgument;

import java.util.List;

/* 
    Пришлось написать свою реализацию класса io.cucumber.core.gherkin.messages.GherkinMessagesDataTableArgument 
    для работы с аргументами таблицы данных в Cucumber.
*/
public class CustomGherkinMessagesDataTableArgument implements DataTableArgument {

    private List<List<String>> cells; // Содержит ячейки таблицы данных
    private int line; // Номер строки, с которой начинается таблица данных

    /**
     * Конструктор для создания экземпляра CustomGherkinMessagesDataTableArgument.
     *
     * @param cells Список списков строк, представляющий ячейки таблицы данных.
     * @param line  Номер строки, с которой начинается таблица данных.
     */
    public CustomGherkinMessagesDataTableArgument(List<List<String>> cells, int line) {
        this.cells = cells;
        this.line = line;
    }

    /**
     * Возвращает ячейки таблицы данных.
     *
     * @return Список списков строк, представляющий ячейки таблицы данных.
     */
    @Override
    public List<List<String>> cells() {
        return cells;
    }

    /**
     * Возвращает номер строки, с которой начинается таблица данных.
     *
     * @return Номер строки таблицы данных.
     */
    @Override
    public int getLine() {
        return line;
    }
}