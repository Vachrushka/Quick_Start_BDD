package ru.lanit.at.api;

import io.qameta.allure.Allure;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.aeonbits.owner.ConfigFactory;
import ru.lanit.at.api.listeners.RestAssuredCustomLogger;
import ru.lanit.at.api.models.RequestModel;
import ru.lanit.at.api.properties.RestConfigurations;
import ru.lanit.at.utils.FileUtil;
import ru.lanit.at.utils.JsonUtil;
import ru.lanit.at.utils.RegexUtil;

import java.io.ByteArrayInputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static ru.lanit.at.utils.ContextHolder.replaceVarsIfPresent;

/**
 * Класс для отправки API-запросов.
 * Создает и настраивает запросы на основе предоставленной модели запроса.
 * 
 * @author Sorokin Boris
 * @version 1.0
 * @since 21.01.2022
 */
public class ApiRequest {
    private final static RestConfigurations CONFIGURATIONS = ConfigFactory.create(RestConfigurations.class,
            System.getProperties(),
            System.getenv());

    private String baseUrl; // Базовый URL для запросов
    private String path; // Путь для запроса
    private Method method; // Метод HTTP (GET, POST и т.д.)
    private String body; // Тело запроса
    private String fullUrl; // Полный URL для запроса
    private Response response; // Ответ на запрос

    private RequestSpecBuilder builder; // Строитель спецификации запроса

    /**
     * Конструктор класса ApiRequest.
     * Инициализирует параметры запроса на основе предоставленной модели запроса.
     *
     * @param requestModel Модель запроса, содержащая информацию о пути, методе и теле запроса.
     */
    public ApiRequest(RequestModel requestModel) {
        this.builder = new RequestSpecBuilder();

        this.baseUrl = CONFIGURATIONS.getBaseUrl(); // Получение базового URL из конфигурации
        this.path = replaceVarsIfPresent(requestModel.getPath()); // Замена переменных в пути
        this.method = Method.valueOf(requestModel.getMethod()); // Установка метода запроса
        this.body = requestModel.getBody(); // Установка тела запроса
        this.fullUrl = replaceVarsIfPresent(requestModel.getUrl()); // Замена переменных в полном URL

        URI uri; // Переменная для хранения URI

        // Проверка, задан ли полный URL
        if (!fullUrl.isEmpty()) {
            uri = URI.create(fullUrl.replace(" ", "+")); // Создание URI из полного URL
        } else {
            uri = URI.create(baseUrl); // Использование базового URL
            builder.setBasePath(path); // Установка пути в спецификацию запроса
        }

        this.builder.setBaseUri(uri); // Установка базового URI в спецификацию запроса
        setBodyFromFile(); // Установка тела запроса из файла, если указано
        addLoggingListener(); // Добавление логгера для запросов и ответов
    }

    /**
     * Получает ответ на запрос.
     *
     * @return Ответ на запрос.
     */
    public Response getResponse() {
        return response; // Возвращает ответ
    }

    /**
     * Устанавливает заголовки для запроса.
     *
     * @param headers Карта заголовков, где ключ - имя заголовка, значение - его значение.
     */
    public void setHeaders(Map<String, String> headers) {
        headers.forEach((k, v) -> {
            builder.addHeader(k, v); // Добавление каждого заголовка в спецификацию запроса
        });
    }

    /**
     * Устанавливает query-параметры для запроса.
     *
     * @param query Карта query-параметров, где ключ - имя параметра, значение - его значение.
     */
    public void setQuery(Map<String, String> query) {
        query.forEach((k, v) -> {
            builder.addQueryParam(k, v); // Добавление каждого query-параметра в спецификацию запроса
        });
    }

    /**
     * Отправляет сформированный запрос и сохраняет ответ.
     */
    public void sendRequest() {
        RequestSpecification requestSpecification = builder.build(); // Создание спецификации запроса

        Response response = given()
                .spec(requestSpecification) // Установка спецификации запроса
                .request(method); // Отправка запроса с указанным методом

        attachRequestResponseToAllure(response, body); // Присоединение запроса и ответа к Allure
        this.response = response; // Сохранение ответа
    }

    /**
     * Устанавливает тело запроса из файла, если оно указано в формате JSON.
     */
    private void setBodyFromFile() {
        if (body != null && RegexUtil.getMatch(body, ".*\\.json")) { // Проверка, что тело запроса указано и является JSON
            body = replaceVarsIfPresent(FileUtil.readBodyFromJsonDir(body)); // Чтение тела запроса из файла
            builder.setBody(body); // Установка тела запроса в спецификацию
        }
    }

    /**
     * Присоединяет тело запроса и тело ответа к шагу отправки запроса в Allure.
     *
     * @param response Ответ на запрос.
     * @param requestBody Тело запроса.
     */
    private void attachRequestResponseToAllure(Response response, String requestBody) {
        if (requestBody != null) { // Проверка, что тело запроса не пустое
            Allure.addAttachment(
                    "Request", // Название вложения
                    "application/json", // Тип контента
                    new ByteArrayInputStream(requestBody.getBytes(StandardCharsets.UTF_8)), // Данные запроса
                    ".txt"); // Расширение файла
        }
        String responseBody = JsonUtil.jsonToUtf(response.body().asPrettyString()); // Преобразование тела ответа в строку
        Allure.addAttachment("Response", "application/json", responseBody, ".txt"); // Присоединение тела ответа
    }

    /**
     * Добавляет логгер, который печатает в консоль данные запросов и ответов.
     */
    private void addLoggingListener() {
        builder.addFilter(new RestAssuredCustomLogger()); // Добавление пользовательского логгера в спецификацию запроса
    }
}