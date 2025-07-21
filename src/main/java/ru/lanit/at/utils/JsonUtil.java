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
     * Преобразует строку в кодировку UTF-8.
     *
     * @param text текст, который необходимо преобразовать
     * @return текст в кодировке UTF-8 (насколько это возможно)
     */
    public static String jsonToUtf(String text) {
        return new String(text.getBytes(), StandardCharsets.UTF_8);
    }

    /**
     * Извлекает данные по указанному JSON Path из JSON-строки.
     *
     * @param body     JSON-строка, из которой необходимо извлечь данные
     * @param jsonPath JSON Path для извлечения значения
     * @return значение, извлеченное из JSON-строки
     * @throws InvalidJsonException если JSON-строка некорректна
     */
    public static String getFieldFromJson(String body, String jsonPath) {
        // Создание конфигурации для работы с JSON с использованием Jackson
        Configuration jacksonConfig = Configuration.builder()
                .mappingProvider(new JacksonMappingProvider())
                .jsonProvider(new JacksonJsonProvider())
                .build();

        String val;
        JsonNode node;
        try {
            // Парсинг JSON-строки и извлечение значения по указанному JSON Path
            node = JsonPath.using(jacksonConfig).parse(body).read(jsonPath, JsonNode.class);
        } catch (InvalidJsonException e) {
            // В случае некорректного JSON, добавляем информацию в отчет Allure
            Allure.addAttachment("INVALID JSON", "application/json", body, ".txt");
            throw new InvalidJsonException("Невалидный json.");
        }

        // Проверка на null или пустое значение
        if (node == null || node.isNull()) {
            val = "null"; // Если значение отсутствует, возвращаем строку "null"
        } else {
            val = node.toString(); // Преобразуем узел в строку
        }

        // Извлечение значения из строки с использованием регулярного выражения
        String matchValue = RegexUtil.getMatchValueByGroupNumber(val, "^\"(.*)\"$", 1);
        val = matchValue == null ? val : matchValue; // Если совпадение не найдено, возвращаем исходное значение
        return val; // Возвращаем извлеченное значение
    }
}