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
 * Класс ApiSteps содержит шаги для работы с API в тестах.
 */
public class ApiSteps {
    private static final Logger LOG = LoggerFactory.getLogger(ApiSteps.class); // Логгер для записи информации
    private ApiRequest apiRequest; // Объект для выполнения API-запросов

    /**
     * Создает новый запрос API с заданной моделью запроса.
     *
     * @param requestModel модель запроса, содержащая необходимые данные для создания запроса
     */
    @И("создать запрос")
    public void createRequest(RequestModel requestModel) {
        apiRequest = new ApiRequest(requestModel); // Инициализация apiRequest с моделью запроса
    }

    /**
     * Добавляет заголовки к запросу из таблицы данных.
     *
     * @param dataTable таблица данных, содержащая заголовки и их значения
     */
    @И("добавить header")
    public void addHeaders(DataTable dataTable) {
        Map<String, String> headers = new HashMap<>(); // Создание карты для заголовков
        dataTable.asLists().forEach(it -> headers.put(it.get(0), replaceVarsIfPresent(it.get(1)))); // Заполнение карты заголовков
        apiRequest.setHeaders(headers); // Установка заголовков в запрос
    }

    /**
     * Добавляет параметры запроса из таблицы данных.
     *
     * @param dataTable таблица данных, содержащая параметры запроса и их значения
     */
    @И("добавить query параметры")
    public void addQuery(DataTable dataTable) {
        Map<String, String> query = new HashMap<>(); // Создание карты для параметров запроса
        dataTable.asLists().forEach(it -> query.put(it.get(0), replaceVarsIfPresent(it.get(1)))); // Заполнение карты параметров
        apiRequest.setQuery(query); // Установка параметров в запрос
    }

    /**
     * Отправляет запрос API.
     */
    @И("отправить запрос")
    public void send() {
        apiRequest.sendRequest(); // Выполнение запроса
    }

    /**
     * Проверяет, соответствует ли статус-код ответа ожидаемому значению.
     *
     * @param code ожидаемый статус-код
     */
    @И("статус код {int}")
    public void expectStatusCode(int code) {
        int actualStatusCode = apiRequest.getResponse().statusCode(); // Получение фактического статус-кода
        Assert.assertEquals(actualStatusCode, code); // Сравнение фактического и ожидаемого статус-кодов
    }

    /**
     * Извлекает данные из ответа и сохраняет их в переменные.
     *
     * @param vars карта, содержащая имена переменных и пути к данным в JSON
     */
    @И("извлечь данные")
    public void extractVariables(Map<String, String> vars) {
        String responseBody = apiRequest.getResponse().body().asPrettyString(); // Получение тела ответа в виде строки
        vars.forEach((k, jsonPath) -> {
            jsonPath = replaceVarsIfPresent(jsonPath); // Замена переменных в пути к данным
            String extractedValue = VariableUtil.extractBrackets(getFieldFromJson(responseBody, jsonPath)); // Извлечение значения из JSON
            ContextHolder.put(k, extractedValue); // Сохранение извлеченного значения в контексте
            Allure.addAttachment(k, "application/json", extractedValue, ".txt"); // Добавление извлеченных данных в отчет Allure
            LOG.info("Извлечены данные: {}={}", k, extractedValue); // Логирование извлеченных данных
        });
    }

    /**
     * Сравнивает ожидаемые и фактические значения.
     *
     * @param table таблица данных, содержащая ожидаемые и фактические значения, а также оператор сравнения
     */
    @И("сравнить значения")
    public void compareVars(DataTable table) {
        table.asLists().forEach(it -> {
            String expect = replaceVarsIfPresent(it.get(0)); // Получение ожидаемого значения
            String actual = replaceVarsIfPresent(it.get(2)); // Получение фактического значения
            boolean compareResult = CompareUtil.compare(expect, actual, it.get(1)); // Сравнение значений
            Assert.assertTrue(compareResult, String.format("Ожидаемое: '%s'\nФактическое: '%s'\nОператор сравнения: '%s'\n", expect, actual, it.get(1))); // Проверка результата сравнения
            Allure.addAttachment(expect, "application/json", expect + it.get(1) + actual, ".txt"); // Добавление результатов сравнения в отчет Allure
            LOG.info("Сравнение значений: {} {} {}", expect, it.get(1), actual); // Логирование результатов сравнения
        });
    }
}