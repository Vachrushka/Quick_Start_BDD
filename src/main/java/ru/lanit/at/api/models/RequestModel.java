package ru.lanit.at.api.models;

import com.google.gson.GsonBuilder;

/**
 * Модель запроса, содержащая информацию о методе, теле, пути и URL запроса.
 */
public class RequestModel {
    private String method; // HTTP метод (GET, POST и т.д.)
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
     * @return метод запроса
     */
    public String getMethod() {
        return method;
    }

    /**
     * Получает тело запроса.
     *
     * @return тело запроса
     */
    public String getBody() {
        return body;
    }

    /**
     * Получает путь запроса.
     *
     * @return путь запроса
     */
    public String getPath() {
        return path;
    }

    /**
     * Получает полный URL запроса.
     *
     * @return полный URL запроса
     */
    public String getUrl() {
        return url;
    }

    /**
     * Возвращает строковое представление объекта RequestModel в формате JSON.
     *
     * @return строка в формате JSON
     */
    @Override
    public String toString() {
        return new GsonBuilder()
                .setPrettyPrinting() // Устанавливает форматирование для удобочитаемости
                .create()
                .toJson(this); // Преобразует объект в JSON
    }
}