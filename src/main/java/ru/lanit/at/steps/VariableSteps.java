package ru.lanit.at.steps;

import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.lanit.at.utils.ContextHolder;
import ru.lanit.at.utils.DataGenerator;

import java.util.Map;

import static ru.lanit.at.utils.ContextHolder.replaceVarsIfPresent;

public class VariableSteps {
    private Logger LOGGER = LogManager.getLogger(this.getClass());

    /**
     * Генерирует значение на основе заданного поля и сохраняет его под указанным именем.
     *
     * @param field - наименование элемента, для которого будет сгенерировано значение
     * @param key   - имя, под которым будет сохранено сгенерированное значение
     */
    @Когда("сгенерировать значение {string} и сохранить под именем {string}")
    public void generateAndSaveValue(String field, String key) {
        String value = DataGenerator.generateValueByMask(field); // Генерация значения по маске
        ContextHolder.asMap().put(key, value); // Сохранение значения в контекст
        LOGGER.info("значение '{}' сохранено под именем '{}'", value, key); // Логирование сохраненного значения
    }

    /**
     * Генерирует переменные на основе переданной таблицы и сохраняет их в контексте.
     *
     * @param table - карта, содержащая пары ключ-значение для генерации переменных
     */
    @И("сгенерировать переменные")
    public void generateVariables(Map<String, String> table) {
        table.forEach((k, v) -> {
            String value = DataGenerator.generateValueByMask(replaceVarsIfPresent(v)); // Генерация значения с заменой переменных
            ContextHolder.put(k, value); // Сохранение сгенерированного значения в контексте
            Allure.addAttachment(k, "application/json", k + ": " + value, ".txt"); // Присоединение сгенерированной переменной к отчету Allure
            LOGGER.info("Сгенерирована переменная: {}={}", k, value); // Логирование сгенерированной переменной
        });
    }

    /**
     * Создает контекстные переменные на основе переданной таблицы.
     *
     * @param table - карта, содержащая пары ключ-значение для создания контекстных переменных
     */
    @И("создать контекстные переменные")
    public void createContextVariables(Map<String, String> table) {
        table.forEach((k, v) -> {
            ContextHolder.put(k, v); // Сохранение переменной в контексте
            LOGGER.info("Сохранена переменная: {}={}", k, v); // Логирование сохраненной переменной
        });
    }
}