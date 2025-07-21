package ru.lanit.at.utils;

/**
 * Перечисление, представляющее адреса стендов.
 * Каждый стенд имеет связанный с ним URL.
 */
public enum Stand {
    GOOGLE("www.google.ru"),  // Стенд Google с соответствующим URL
    YANDEX("ya.ru");          // Стенд Yandex с соответствующим URL

    private String url; // URL стенда

    /**
     * Конструктор для инициализации URL стенда.
     *
     * @param url URL стенда
     */
    Stand(String url) {
        this.url = url;
    }

    /**
     * Получает стенд по его имени.
     *
     * @param value имя стенда
     * @return соответствующий стенд
     * @throws RuntimeException если стенд с указанным именем не найден
     */
    public static Stand getByName(String value) {
        // Преобразуем массив значений перечисления в поток и ищем стенд по имени
        return Arrays.stream(values())
                .filter(stand -> stand.name().equalsIgnoreCase(value)) // Сравниваем имена стендов без учета регистра
                .findFirst() // Берем первый найденный стенд
                .orElseThrow(() -> new RuntimeException("Не определен подходящий стенд с именем " + value)); // Генерируем исключение, если стенд не найден
    }

    /**
     * Получает URL-адрес стенда.
     *
     * @return URL стенда
     */
    public String getUrlPath() {
        return url; // Возвращаем URL стенда
    }
}