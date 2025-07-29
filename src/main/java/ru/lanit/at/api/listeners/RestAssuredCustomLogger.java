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
 * Класс RestAssuredCustomLogger реализует интерфейс Filter и используется для логирования 
 * HTTP-запросов и ответов в процессе тестирования API с использованием библиотеки RestAssured.
 * 
 * @author Sorokin Boris
 * @version 1.0
 * @since 21.01.2022
 */
public class RestAssuredCustomLogger implements Filter {

    /**
     * Метод filter перехватывает HTTP-запрос и ответ, логирует информацию о них 
     * и возвращает ответ.
     * 
     * @param requestSpec спецификация запроса, содержащая информацию о запросе.
     * @param responseSpec спецификация ответа, содержащая информацию о ответе.
     * @param context контекст фильтрации, используемый для передачи управления следующему фильтру.
     * @return Response объект, представляющий ответ от сервера.
     */
    @Override
    public Response filter(FilterableRequestSpecification requestSpec
            , FilterableResponseSpecification responseSpec
            , FilterContext context) {
        // Получаем ответ от следующего фильтра в цепочке
        Response response = context.next(requestSpec, responseSpec);

        // Декодируем URI запроса
        String uri = UrlDecoder.urlDecode(requestSpec.getURI(),
                Charset.forName(requestSpec
                        .getConfig()
                        .getEncoderConfig()
                        .defaultQueryParameterCharset()),
                true);

        StringBuilder stringBuilder = new StringBuilder();

        // Логируем информацию о запросе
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
        
        // Логируем информацию о ответе
        stringBuilder.append("------------- RESPONSE -------------\n");
        stringBuilder.append("Status code: ")
                .append(response.statusCode())
                .append("\n");
        stringBuilder.append("Response Body: \n")
                .append(response.getBody().asPrettyString());
        
        // Выводим лог в консоль
        System.out.println(stringBuilder);
        
        // Возвращаем ответ
        return response;
    }
}