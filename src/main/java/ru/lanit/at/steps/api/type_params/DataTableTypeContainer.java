package ru.lanit.at.steps.api.type_params;

import io.cucumber.java.DataTableType;
import ru.lanit.at.api.models.RequestModel;

import java.util.Map;

/**
 * Класс, который содержит методы для преобразования данных таблицы в модели запросов.
 */
public class DataTableTypeContainer {

    /**
     * Преобразует строку данных таблицы в объект RequestModel.
     *
     * @param entry карта, содержащая данные запроса, где ключи - это названия полей,
     *              а значения - соответствующие значения полей.
     * @return объект RequestModel, созданный на основе данных из карты.
     */
    @DataTableType
    public RequestModel requestModel(Map<String, String> entry) {
        return new RequestModel(
                entry.get("method"), // Получаем метод запроса из карты
                entry.get("body"),   // Получаем тело запроса из карты
                entry.get("path"),   // Получаем путь запроса из карты
                entry.get("url")     // Получаем URL запроса из карты
        );
    }

}