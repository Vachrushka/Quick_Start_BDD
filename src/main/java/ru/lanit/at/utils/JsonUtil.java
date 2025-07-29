package ru.lanit.at.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.InvalidJsonException;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.spi.json.JacksonJsonProvider;
import com.jayway.jsonpath.spi.mapper.JacksonMappingProvider;
import io.qameta.allure.Allure;

import java.nio.charset.StandardCharsets;

/**
 * Утилитарный класс для работы с JSON.
 * Предоставляет методы для парсинга JSON и извлечения данных по JSON Path.
 */
public class JsonUtil {

    /**
     * Преобразует строку в кодировке UTF-8.
     *
     * @param text текст в исходной кодировке
     * @return текст в UTF-8 (насколько это возможно)
     */
    public static String jsonToUtf(String text) {
        return new String(text.getBytes(), StandardCharsets.UTF_8);
    }

    /**
     * Извлекает данные по JSON Path из переданного JSON.
     *
     * @param body     JSON в виде строки
     * @param jsonPath JSON Path для извлечения данных
     * @return значение, найденное по указанному JSON Path
     * @throws InvalidJsonException если переданный JSON недействителен
     */
    public static String getFieldFromJson(String body, String jsonPath) {
        // Создание конфигурации для парсинга JSON с использованием Jackson
        Configuration jacksonConfig = Configuration.builder()
                .mappingProvider(new JacksonMappingProvider())
                .jsonProvider(new JacksonJsonProvider())
                .build();

        String val;
        JsonNode node;
        try {
            // Парсинг JSON и извлечение значения по JSON Path
            node = JsonPath.using(jacksonConfig).parse(body).read(jsonPath, JsonNode.class);
        } catch (InvalidJsonException e) {
            // Добавление вложения в отчет Allure при возникновении ошибки
            Allure.addAttachment("INVALID JSON", "application/json", body, ".txt");
            throw new InvalidJsonException("Невалидный json.");
        }

        // Проверка, найдено ли значение
        if (node == null || node.isNull()) {
            val = "null"; // Если значение null, присваиваем строку "null"
        } else {
            val = node.toString(); // Преобразуем найденный узел в строку
        }

        // Извлечение значения из строки с использованием регулярного выражения
        String matchValue = RegexUtil.getMatchValueByGroupNumber(val, "^\"(.*)\"$", 1);
        val = matchValue == null ? val : matchValue; // Если совпадение не найдено, используем исходное значение
        return val; // Возвращаем извлеченное значение
    }
}