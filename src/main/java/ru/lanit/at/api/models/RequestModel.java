package ru.lanit.at.api.models;

import com.google.gson.GsonBuilder;

/**
 * Класс, представляющий модель запроса с необходимыми параметрами.
 * Содержит информацию о методе, теле, пути и URL запроса.
 */
public class RequestModel {
    /** Метод запроса (например, GET, POST и т.д.) */
    private String method;
    
    /** Тело запроса, содержащее данные, которые будут отправлены на сервер */
    private String body;
    
    /** Путь запроса, указывающий на ресурс на сервере */
    private String path;
    
    /** Полный URL запроса, включая протокол и домен */
    private String url;

    /**
     * Конструктор для создания экземпляра RequestModel.
     *
     * @param method Метод запроса (например, GET, POST).
     * @param body Тело запроса, содержащее данные для отправки.
     * @param path Путь запроса, указывающий на ресурс на сервере.
     * @param url Полный URL запроса, включая протокол и домен.
     */
    public RequestModel(String method, String body, String path, String url) {
        this.method = method;
        this.body = body;
        this.path = path;
        this.url = url;
    }

    /**
     * Получает метод запроса.
     *
     * @return Метод запроса.
     */
    public String getMethod() {
        return method;
    }

    /**
     * Получает тело запроса.
     *
     * @return Тело запроса.
     */
    public String getBody() {
        return body;
    }

    /**
     * Получает путь запроса.
     *
     * @return Путь запроса.
     */
    public String getPath() {
        return path;
    }

    /**
     * Получает полный URL запроса.
     *
     * @return Полный URL запроса.
     */
    public String getUrl() {
        return url;
    }

    /**
     * Возвращает строковое представление объекта в формате JSON.
     *
     * @return Строка в формате JSON, представляющая объект RequestModel.
     */
    @Override
    public String toString() {
        return new GsonBuilder()
                .setPrettyPrinting() // Устанавливает форматирование для удобочитаемости
                .create()
                .toJson(this); // Преобразует объект в JSON
    }
}