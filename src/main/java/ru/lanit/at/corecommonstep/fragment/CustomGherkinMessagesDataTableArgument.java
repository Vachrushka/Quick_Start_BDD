package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.gherkin.DataTableArgument;

import java.util.List;

/**
 * Класс, реализующий интерфейс DataTableArgument для работы с таблицами данных в формате Gherkin.
 * 
 * Эта реализация позволяет хранить и извлекать данные таблицы, а также информацию о строке,
 * в которой находится таблица в исходном файле.
 */
public class CustomGherkinMessagesDataTableArgument implements DataTableArgument {

    // Список строк таблицы, каждая строка представлена как список строк
    private List<List<String>> cells;
    
    // Номер строки, в которой находится таблица в исходном файле
    private int line;

    /**
     * Конструктор для создания экземпляра CustomGherkinMessagesDataTableArgument.
     *
     * @param cells Список строк таблицы, каждая строка представлена как список строк.
     * @param line Номер строки, в которой находится таблица в исходном файле.
     */
    public CustomGherkinMessagesDataTableArgument(List<List<String>> cells, int line) {
        this.cells = cells;
        this.line = line;
    }

    /**
     * Возвращает список строк таблицы.
     *
     * @return Список строк таблицы, каждая строка представлена как список строк.
     */
    @Override
    public List<List<String>> cells() {
        return cells;
    }

    /**
     * Возвращает номер строки, в которой находится таблица в исходном файле.
     *
     * @return Номер строки таблицы.
     */
    @Override
    public int getLine() {
        return line;
    }
}