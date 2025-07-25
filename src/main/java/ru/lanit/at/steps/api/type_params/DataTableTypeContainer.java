package ru.lanit.at.steps.api.type_params;

import io.cucumber.java.DataTableType;
import ru.lanit.at.api.models.RequestModel;

import java.util.Map;

/**
 * Контейнер для типов данных таблиц, используемых в Cucumber.
 * Содержит методы для преобразования данных из таблицы в объекты.
 */
public class DataTableTypeContainer {

    /**
     * Преобразует строку таблицы в объект RequestModel.
     *
     * @param entry карта, содержащая данные строки таблицы, где ключи - это названия столбцов,
     *              а значения - соответствующие данные.
     * @return новый объект RequestModel, созданный на основе данных из карты.
     */
    @DataTableType
    public RequestModel requestModel(Map<String, String> entry) {
        return new RequestModel(
                entry.get("method"), // Получаем метод из карты
                entry.get("body"),   // Получаем тело запроса из карты
                entry.get("path"),   // Получаем путь из карты
                entry.get("url")     // Получаем URL из карты
        );
    }

}