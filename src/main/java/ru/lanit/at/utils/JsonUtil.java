package ru.lanit.at.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.InvalidJsonException;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.spi.json.JacksonJsonProvider;
import com.jayway.jsonpath.spi.mapper.JacksonMappingProvider;
import io.qameta.allure.Allure;

import java.nio.charset.StandardCharsets;

public class JsonUtil {

    /**
     * Преобразует текст в кодировку UTF-8.
     *
     * @param text текст, который необходимо преобразовать
     * @return текст в кодировке UTF-8 (насколько это возможно)
     */
    public static String jsonToUtf(String text) {
        return new String(text.getBytes(), StandardCharsets.UTF_8);
    }

    /**
     * Извлекает данные из JSON по заданному JSONPath.
     *
     * @param body     строка в формате JSON, из которой нужно извлечь данные
     * @param jsonPath путь к данным в формате JSONPath
     * @return значение, извлеченное из JSON
     * @throws InvalidJsonException если входной JSON некорректен
     */
    public static String getFieldFromJson(String body, String jsonPath) {
        // Создание конфигурации для работы с JSON с использованием Jackson
        Configuration jacksonConfig = Configuration.builder()
                .mappingProvider(new JacksonMappingProvider())
                .jsonProvider(new JacksonJsonProvider())
                .build();

        String val; // Переменная для хранения извлеченного значения
        JsonNode node; // Узел JSON, из которого будем извлекать данные
        try {
            // Парсинг тела JSON и извлечение значения по указанному JSONPath
            node = JsonPath.using(jacksonConfig).parse(body).read(jsonPath, JsonNode.class);
        } catch (InvalidJsonException e) {
            // Если JSON некорректен, добавляем его в отчет Allure и выбрасываем исключение
            Allure.addAttachment("INVALID JSON", "application/json", body, ".txt");
            throw new InvalidJsonException("Невалидный json.");
        }

        // Проверка, извлечен ли узел, и установка значения по умолчанию
        if (node == null || node.isNull()) {
            val = "null"; // Если узел пустой или равен null, устанавливаем значение "null"
        } else {
            val = node.toString(); // Преобразуем узел в строку
        }

        // Извлечение значения из строки с использованием регулярного выражения
        String matchValue = RegexUtil.getMatchValueByGroupNumber(val, "^\"(.*)\"$", 1);
        val = matchValue == null ? val : matchValue; // Если совпадение не найдено, оставляем исходное значение
        return val; // Возвращаем извлеченное значение
    }
}