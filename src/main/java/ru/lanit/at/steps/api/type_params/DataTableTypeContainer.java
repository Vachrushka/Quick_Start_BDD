package ru.lanit.at.steps.api.type_params;

import io.cucumber.java.DataTableType;
import ru.lanit.at.api.models.RequestModel;

import java.util.Map;

/**
 * Класс контейнера для типов данных таблицы, используемых в Cucumber.
 * Содержит методы для преобразования строк таблицы в объекты модели запросов.
 */
public class DataTableTypeContainer {

    /**
     * Преобразует строку таблицы в объект RequestModel.
     *
     * @param entry карта, содержащая значения для полей модели запроса,
     *              где ключи - это названия полей, а значения - соответствующие данные.
     * @return новый объект RequestModel, созданный на основе данных из карты.
     */
    @DataTableType
    public RequestModel requestModel(Map<String, String> entry) {
        return new RequestModel(
                entry.get("method"), // Получение метода запроса из карты
                entry.get("body"),   // Получение тела запроса из карты
                entry.get("path"),   // Получение пути запроса из карты
                entry.get("url")     // Получение URL запроса из карты
        );
    }

}