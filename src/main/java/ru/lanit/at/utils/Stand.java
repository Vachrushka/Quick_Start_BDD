package ru.lanit.at.utils;

import java.util.Arrays;

/**
 * Адреса стендов
 * 
 * Этот перечисляемый тип (enum) содержит список доступных стендов и их URL-адреса.
 */
public enum Stand {
    GOOGLE("www.google.ru"), // Стенд для Google
    YANDEX("ya.ru"); // Стенд для Яндекса

    private String url; // URL-адрес стенда

    /**
     * Конструктор для инициализации URL-адреса стенда.
     * 
     * @param url URL-адрес стенда
     */
    Stand(String url) {
        this.url = url;
    }

    /**
     * Получает стенд по его имени.
     * 
     * @param value Имя стенда, по которому нужно найти соответствующий объект.
     * @return Объект стенда, соответствующий переданному имени.
     * @throws RuntimeException Если стенд с указанным именем не найден.
     */
    public static Stand getByName(String value) {
        // Преобразуем массив значений перечисления в поток и ищем стенд по имени
        return Arrays.stream(values())
                .filter(stand -> stand.name().equalsIgnoreCase(value)) // Сравниваем имя стенда без учета регистра
                .findFirst() // Берем первый найденный элемент
                .orElseThrow(() -> new RuntimeException("Не определен подходящий стенд с именем " + value)); // Генерируем исключение, если стенд не найден
    }

    /**
     * Получает URL-адрес стенда.
     * 
     * @return URL-адрес стенда.
     */
    public String getUrlPath() {
        return url; // Возвращаем URL-адрес стенда
    }
}