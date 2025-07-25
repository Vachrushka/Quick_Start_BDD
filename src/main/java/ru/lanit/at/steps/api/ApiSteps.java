package ru.lanit.at.steps.api;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ru.И;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import ru.lanit.at.api.ApiRequest;
import ru.lanit.at.api.models.RequestModel;
import ru.lanit.at.utils.CompareUtil;
import ru.lanit.at.utils.ContextHolder;
import ru.lanit.at.utils.VariableUtil;

import java.util.HashMap;
import java.util.Map;

import static ru.lanit.at.utils.ContextHolder.replaceVarsIfPresent;
import static ru.lanit.at.utils.JsonUtil.getFieldFromJson;

/**
 * Класс, содержащий шаги для работы с API в тестах.
 */
public class ApiSteps {
    private static final Logger LOG = LoggerFactory.getLogger(ApiSteps.class);
    private ApiRequest apiRequest;

    /**
     * Создает новый запрос API с заданной моделью запроса.
     *
     * @param requestModel Модель запроса, содержащая необходимые данные.
     */
    @И("создать запрос")
    public void createRequest(RequestModel requestModel) {
        apiRequest = new ApiRequest(requestModel);
    }

    /**
     * Добавляет заголовки к запросу из таблицы данных.
     *
     * @param dataTable Таблица данных, содержащая заголовки и их значения.
     */
    @И("добавить header")
    public void addHeaders(DataTable dataTable) {
        Map<String, String> headers = new HashMap<>();
        // Преобразуем таблицу данных в карту заголовков
        dataTable.asLists().forEach(it -> headers.put(it.get(0), replaceVarsIfPresent(it.get(1))));
        apiRequest.setHeaders(headers);
    }

    /**
     * Добавляет параметры запроса из таблицы данных.
     *
     * @param dataTable Таблица данных, содержащая параметры запроса.
     */
    @И("добавить query параметры")
    public void addQuery(DataTable dataTable) {
        Map<String, String> query = new HashMap<>();
        // Преобразуем таблицу данных в карту параметров запроса
        dataTable.asLists().forEach(it -> query.put(it.get(0), replaceVarsIfPresent(it.get(1))));
        apiRequest.setQuery(query);
    }

    /**
     * Отправляет сформированный запрос API.
     */
    @И("отправить запрос")
    public void send() {
        apiRequest.sendRequest();
    }

    /**
     * Проверяет, соответствует ли статус код ответа ожидаемому значению.
     *
     * @param code Ожидаемый статус код.
     */
    @И("статус код {int}")
    public void expectStatusCode(int code) {
        int actualStatusCode = apiRequest.getResponse().statusCode();
        Assert.assertEquals(actualStatusCode, code);
    }

    /**
     * Извлекает данные из ответа и сохраняет их в контексте.
     *
     * @param vars Карта, где ключи - имена переменных, а значения - пути к данным в JSON.
     */
    @И("извлечь данные")
    public void extractVariables(Map<String, String> vars) {
        String responseBody = apiRequest.getResponse().body().asPrettyString();
        vars.forEach((k, jsonPath) -> {
            jsonPath = replaceVarsIfPresent(jsonPath);
            // Извлекаем значение по заданному пути из JSON
            String extractedValue = VariableUtil.extractBrackets(getFieldFromJson(responseBody, jsonPath));
            ContextHolder.put(k, extractedValue);
            Allure.addAttachment(k, "application/json", extractedValue, ".txt");
            LOG.info("Извлечены данные: {}={}", k, extractedValue);
        });
    }

    /**
     * Сравнивает ожидаемые и фактические значения.
     *
     * @param table Таблица данных, содержащая ожидаемые и фактические значения для сравнения.
     */
    @И("сравнить значения")
    public void compareVars(DataTable table) {
        table.asLists().forEach(it -> {
            String expect = replaceVarsIfPresent(it.get(0));
            String actual = replaceVarsIfPresent(it.get(2));
            // Сравниваем значения с использованием заданного оператора
            boolean compareResult = CompareUtil.compare(expect, actual, it.get(1));
            Assert.assertTrue(compareResult, String.format("Ожидаемое: '%s'\nФактическое: '%s'\nОператор сравнения: '%s'\n", expect, actual, it.get(1)));
            Allure.addAttachment(expect, "application/json", expect + it.get(1) + actual, ".txt");
            LOG.info("Сравнение значений: {} {} {}", expect, it.get(1), actual);
        });
    }
}