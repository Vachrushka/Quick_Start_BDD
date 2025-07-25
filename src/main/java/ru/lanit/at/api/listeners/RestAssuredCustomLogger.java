package ru.lanit.at.api.listeners;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.filter.log.UrlDecoder;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import java.nio.charset.Charset;

import static ru.lanit.at.utils.ContextHolder.replaceVarsIfPresent;


/**
 * Класс RestAssuredCustomLogger реализует интерфейс Filter 
 * и предоставляет возможность логирования запросов и ответов 
 * при использовании библиотеки RestAssured.
 */
public class RestAssuredCustomLogger implements Filter {

    /**
     * Метод filter обрабатывает входящие запросы и ответы, 
     * логируя их детали, такие как URL, метод, заголовки, 
     * параметры запроса и тело запроса, а также статус код 
     * и тело ответа.
     *
     * @param requestSpec  спецификация запроса, содержащая 
     *                     информацию о запросе.
     * @param responseSpec спецификация ответа, содержащая 
     *                     информацию о ответе.
     * @param context      контекст фильтрации, который позволяет 
     *                     передать управление следующему фильтру.
     * @return Response    ответ от сервера, полученный после 
     *                     выполнения запроса.
     */
    @Override
    public Response filter(FilterableRequestSpecification requestSpec
            , FilterableResponseSpecification responseSpec
            , FilterContext context) {
        // Выполняем запрос и получаем ответ
        Response response = context.next(requestSpec, responseSpec);

        // Декодируем URL запроса
        String uri = UrlDecoder.urlDecode(requestSpec.getURI(),
                Charset.forName(requestSpec
                        .getConfig()
                        .getEncoderConfig()
                        .defaultQueryParameterCharset()),
                true);

        StringBuilder stringBuilder = new StringBuilder();

        // Логируем детали запроса
        stringBuilder.append("------------- REQUEST -------------\n");
        stringBuilder.append("URL: ")
                .append(uri).append("\n")
                .append("Method: ").append(requestSpec.getMethod()).append("\n");
        
        // Логируем заголовки запроса
        requestSpec.getHeaders().asList().forEach(header -> stringBuilder
                .append("Header: ")
                .append(replaceVarsIfPresent(header.getName()))
                .append("=")
                .append(replaceVarsIfPresent(header.getValue()))
                .append("\n"));
        
        // Логируем параметры запроса
        requestSpec.getQueryParams().forEach((k, v) -> stringBuilder
                .append("Query: ")
                .append(replaceVarsIfPresent(k))
                .append("=")
                .append(replaceVarsIfPresent(v))
                .append("\n"));
        
        // Логируем тело запроса
        stringBuilder.append("Request Body: \n")
                .append(replaceVarsIfPresent(requestSpec.getBody()))
                .append("\n");
        
        // Логируем детали ответа
        stringBuilder.append("------------- RESPONSE -------------\n");
        stringBuilder.append("Status code: ")
                .append(response.statusCode())
                .append("\n");
        stringBuilder.append("Response Body: \n")
                .append(response.getBody().asPrettyString());
        
        // Выводим лог в консоль
        System.out.println(stringBuilder);
        return response; // Возвращаем ответ от сервера
    }
}