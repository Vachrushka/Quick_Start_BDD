package ru.lanit.at.utils;

import java.util.Arrays;

/**
 * Enum, представляющий адреса стендов.
 * Содержит список доступных стендов и методы для работы с ними.
 */
public enum Stand {
    /** Стенд Google с соответствующим URL */
    GOOGLE("www.google.ru"),
    
    /** Стенд Yandex с соответствующим URL */
    YANDEX("ya.ru");

    /** URL адрес стенда */
    private String url;

    /**
     * Конструктор для создания экземпляра стенда с заданным URL.
     *
     * @param url URL адрес стенда
     */
    Stand(String url) {
        this.url = url;
    }

    /**
     * Получает стенд по его имени.
     *
     * @param value имя стенда, которое нужно найти
     * @return соответствующий стенд
     * @throws RuntimeException если стенд с указанным именем не найден
     */
    public static Stand getByName(String value) {
        // Фильтруем значения перечисления и ищем стенд по имени
        return Arrays.stream(values())
                .filter(stand -> stand.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Не определен подходящий стенд с именем " + value));
    }

    /**
     * Получает URL путь стенда.
     *
     * @return URL адрес стенда
     */
    public String getUrlPath() {
        return url;
    }
}