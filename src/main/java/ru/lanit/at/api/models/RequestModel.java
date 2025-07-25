package ru.lanit.at.api.models;

import com.google.gson.GsonBuilder;

/**
 * Модель запроса, содержащая информацию о методе, теле, пути и URL запроса.
 */
public class RequestModel {
    private String method; // HTTP метод запроса (например, GET, POST)
    private String body; // Тело запроса
    private String path; // Путь запроса
    private String url; // Полный URL запроса

    /**
     * Конструктор для создания экземпляра RequestModel.
     *
     * @param method HTTP метод запроса
     * @param body Тело запроса
     * @param path Путь запроса
     * @param url Полный URL запроса
     */
    public RequestModel(String method, String body, String path, String url) {
        this.method = method;
        this.body = body;
        this.path = path;
        this.url = url;
    }

    /**
     * Получает HTTP метод запроса.
     *
     * @return HTTP метод запроса
     */
    public String getMethod() {
        return method;
    }

    /**
     * Получает тело запроса.
     *
     * @return Тело запроса
     */
    public String getBody() {
        return body;
    }

    /**
     * Получает путь запроса.
     *
     * @return Путь запроса
     */
    public String getPath() {
        return path;
    }

    /**
     * Получает полный URL запроса.
     *
     * @return Полный URL запроса
     */
    public String getUrl() {
        return url;
    }

    /**
     * Возвращает строковое представление объекта в формате JSON.
     *
     * @return Строка в формате JSON, представляющая объект RequestModel
     */
    @Override
    public String toString() {
        return new GsonBuilder()
                .setPrettyPrinting() // Устанавливает форматирование для удобочитаемости
                .create()
                .toJson(this); // Преобразует объект в JSON
    }
}