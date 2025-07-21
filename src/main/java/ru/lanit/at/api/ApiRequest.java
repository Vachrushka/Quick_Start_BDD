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
 * Создает и настраивает запросы, а также обрабатывает ответы.
 * 
 * Created by Sorokin Boris on 21.01.2022.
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
    private Response response; // Ответ от сервера

    private RequestSpecBuilder builder; // Строитель спецификации запроса

    /**
     * Конструктор класса ApiRequest.
     * Инициализирует параметры запроса на основе модели запроса.
     *
     * @param requestModel модель запроса, содержащая информацию о пути, методе и теле запроса
     */
    public ApiRequest(RequestModel requestModel) {
        this.builder = new RequestSpecBuilder();

        this.baseUrl = CONFIGURATIONS.getBaseUrl();
        this.path = replaceVarsIfPresent(requestModel.getPath());
        this.method = Method.valueOf(requestModel.getMethod());
        this.body = requestModel.getBody();
        this.fullUrl = replaceVarsIfPresent(requestModel.getUrl());

        URI uri;

        // Если полный URL не пустой, создаем URI из него, иначе используем базовый URL
        if (!fullUrl.isEmpty()) {
            uri = URI.create(fullUrl.replace(" ", "+"));
        } else {
            uri = URI.create(baseUrl);
            builder.setBasePath(path);
        }

        this.builder.setBaseUri(uri); // Устанавливаем базовый URI для запроса
        setBodyFromFile(); // Устанавливаем тело запроса из файла, если это необходимо
        addLoggingListener(); // Добавляем логгер для отслеживания запросов и ответов
    }

    /**
     * Получает ответ от последнего отправленного запроса.
     *
     * @return объект Response, содержащий ответ от сервера
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Устанавливает заголовки для запроса.
     *
     * @param headers карта заголовков, где ключ - имя заголовка, значение - его значение
     */
    public void setHeaders(Map<String, String> headers) {
        headers.forEach((k, v) -> {
            builder.addHeader(k, v); // Добавляем каждый заголовок в спецификацию запроса
        });
    }

    /**
     * Устанавливает query-параметры для запроса.
     *
     * @param query карта query-параметров, где ключ - имя параметра, значение - его значение
     */
    public void setQuery(Map<String, String> query) {
        query.forEach((k, v) -> {
            builder.addQueryParam(k, v); // Добавляем каждый query-параметр в спецификацию запроса
        });
    }

    /**
     * Отправляет сформированный запрос и сохраняет ответ.
     */
    public void sendRequest() {
        RequestSpecification requestSpecification = builder.build(); // Строим спецификацию запроса

        // Отправляем запрос и получаем ответ
        Response response = given()
                .spec(requestSpecification)
                .request(method);

        attachRequestResponseToAllure(response, body); // Присоединяем запрос и ответ к отчету Allure
        this.response = response; // Сохраняем ответ
    }

    /**
     * Устанавливает тело запроса из файла, если указано.
     * Если тело запроса является путем к JSON-файлу, загружает содержимое файла.
     */
    private void setBodyFromFile() {
        if (body != null && RegexUtil.getMatch(body, ".*\\.json")) {
            body = replaceVarsIfPresent(FileUtil.readBodyFromJsonDir(body)); // Читаем тело из JSON-файла
            builder.setBody(body); // Устанавливаем тело запроса
        }
    }

    /**
     * Присоединяет тело запроса и тело ответа к отчету Allure.
     *
     * @param response ответ от сервера
     * @param requestBody тело запроса
     */
    private void attachRequestResponseToAllure(Response response, String requestBody) {
        if (requestBody != null) {
            Allure.addAttachment(
                    "Request",
                    "application/json",
                    new ByteArrayInputStream(requestBody.getBytes(StandardCharsets.UTF_8)),
                    ".txt"); // Присоединяем тело запроса
        }
        String responseBody = JsonUtil.jsonToUtf(response.body().asPrettyString());
        Allure.addAttachment("Response", "application/json", responseBody, ".txt"); // Присоединяем тело ответа
    }

    /**
     * Добавляет логгер, который печатает в консоль данные запросов и ответов.
     */
    private void addLoggingListener() {
        builder.addFilter(new RestAssuredCustomLogger()); // Добавляем кастомный логгер в спецификацию запроса
    }
}