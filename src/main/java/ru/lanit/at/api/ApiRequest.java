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
 * Класс ApiRequest предназначен для формирования и отправки HTTP-запросов.
 * Он использует RestAssured для работы с RESTful API.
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
     * 
     * @param requestModel Модель запроса, содержащая информацию о пути, методе и теле запроса.
     */
    public ApiRequest(RequestModel requestModel) {
        this.builder = new RequestSpecBuilder();

        this.baseUrl = CONFIGURATIONS.getBaseUrl(); // Получаем базовый URL из конфигураций
        this.path = replaceVarsIfPresent(requestModel.getPath()); // Заменяем переменные в пути
        this.method = Method.valueOf(requestModel.getMethod()); // Устанавливаем метод запроса
        this.body = requestModel.getBody(); // Устанавливаем тело запроса
        this.fullUrl = replaceVarsIfPresent(requestModel.getUrl()); // Заменяем переменные в полном URL

        URI uri;

        // Если полный URL не пустой, создаем URI из него, иначе используем базовый URL
        if (!fullUrl.isEmpty()) {
            uri = URI.create(fullUrl.replace(" ", "+")); // Заменяем пробелы на '+'
        } else {
            uri = URI.create(baseUrl);
            builder.setBasePath(path); // Устанавливаем путь в спецификации запроса
        }

        this.builder.setBaseUri(uri); // Устанавливаем базовый URI в спецификации запроса
        setBodyFromFile(); // Устанавливаем тело запроса из файла, если это необходимо
        addLoggingListener(); // Добавляем логгер для отслеживания запросов и ответов
    }

    /**
     * Получает ответ от сервера.
     * 
     * @return Ответ от сервера.
     */
    public Response getResponse() {
        return response; // Возвращаем ответ
    }

    /**
     * Устанавливает заголовки для запроса.
     * 
     * @param headers Карта заголовков, где ключ - имя заголовка, значение - его значение.
     */
    public void setHeaders(Map<String, String> headers) {
        headers.forEach((k, v) -> {
            builder.addHeader(k, v); // Добавляем каждый заголовок в спецификацию запроса
        });
    }

    /**
     * Устанавливает query-параметры для запроса.
     * 
     * @param query Карта query-параметров, где ключ - имя параметра, значение - его значение.
     */
    public void setQuery(Map<String, String> query) {
        query.forEach((k, v) -> {
            builder.addQueryParam(k, v); // Добавляем каждый query-параметр в спецификацию запроса
        });
    }

    /**
     * Отправляет сформированный запрос и получает ответ от сервера.
     */
    public void sendRequest() {
        RequestSpecification requestSpecification = builder.build(); // Строим спецификацию запроса

        Response response = given()
                .spec(requestSpecification) // Устанавливаем спецификацию запроса
                .request(method); // Отправляем запрос с указанным методом

        attachRequestResponseToAllure(response, body); // Аттачим запрос и ответ в Allure
        this.response = response; // Сохраняем ответ
    }

    /**
     * Устанавливает тело запроса из файла, если тело запроса указано в формате JSON.
     */
    private void setBodyFromFile() {
        if (body != null && RegexUtil.getMatch(body, ".*\\.json")) { // Проверяем, является ли тело JSON-файлом
            body = replaceVarsIfPresent(FileUtil.readBodyFromJsonDir(body)); // Читаем тело из файла
            builder.setBody(body); // Устанавливаем тело в спецификацию запроса
        }
    }

    /**
     * Аттачит тело запроса и тело ответа в шаг отправки запроса для Allure.
     * 
     * @param response Ответ от сервера.
     * @param requestBody Тело запроса.
     */
    private void attachRequestResponseToAllure(Response response, String requestBody) {
        if (requestBody != null) {
            Allure.addAttachment(
                    "Request", // Имя аттача
                    "application/json", // Тип контента
                    new ByteArrayInputStream(requestBody.getBytes(StandardCharsets.UTF_8)), // Данные запроса
                    ".txt"); // Расширение файла
        }
        String responseBody = JsonUtil.jsonToUtf(response.body().asPrettyString()); // Получаем тело ответа в формате JSON
        Allure.addAttachment("Response", "application/json", responseBody, ".txt"); // Аттачим тело ответа
    }

    /**
     * Добавляет логгер, который печатает в консоль данные запросов и ответов.
     */
    private void addLoggingListener() {
        builder.addFilter(new RestAssuredCustomLogger()); // Добавляем кастомный логгер в спецификацию запроса
    }
}