package ru.lanit.at.utils;

import com.codeborne.selenide.Selenide;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.lanit.at.utils.allure.AllureHelper;

import java.net.URI;
import java.net.URL;

import static io.restassured.RestAssured.given;

public class VideoSaveHelper {
    private final static Logger LOGGER = LoggerFactory.getLogger(VideoSaveHelper.class);

    private final String sessionId;
    private final String hubUrl;

    /**
     * Конструктор класса VideoSaveHelper.
     *
     * @param sessionId идентификатор сессии, к которой будет прикреплено видео.
     * @param hubUrl    URL хаба, где хранится видео.
     */
    public VideoSaveHelper(String sessionId, String hubUrl) {
        this.sessionId = sessionId;
        this.hubUrl = hubUrl;
    }

    /**
     * Метод для прикрепления видео к Аллюр отчету.
     * Ожидает завершения формирования видео и затем прикрепляет его к отчету.
     */
    public void attachVideoFileRest() {
        waitVideoFileDone(); // Ожидание завершения формирования видео
        Response response = RestAssured.given().when()
                .get(buildVideoURL(sessionId)); // Получение видео по URL
        AllureHelper.attachSelenoidVideo("Video", response
                .then().extract().asInputStream()); // Прикрепление видео к отчету
    }

    /**
     * Метод для удаления видео из селенойда.
     * Удаляет видео по идентификатору сессии. В случае ошибки выводит предупреждение в лог.
     */
    public void deleteSelenoidVideoRest() {
        try {
            given().delete(buildVideoURL(sessionId)).then().statusCode(200); // Удаление видео
        } catch (Exception e) {
            LOGGER.warn("Произошла ошибка при удалении видео: " + e.getMessage()); // Логирование ошибки
        }
    }

    /**
     * Метод для построения URL с видео файлом.
     *
     * @param sessionId идентификатор сессии, для которой строится URL.
     * @return URL для скачивания видео файла.
     * @throws RuntimeException если не удалось создать URL.
     */
    private URL buildVideoURL(String sessionId) {
        try {
            URI uri = new URI("http", hubUrl, "/video/" + sessionId + ".mp4", null, null); // Создание URI
            URL url = uri.toURL(); // Преобразование URI в URL
            LOGGER.info("URL для скачивания файла с видео  = " + url); // Логирование URL
            return url;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать url для скачивания видео", e); // Обработка исключения
        }
    }

    /**
     * Ожидание формирования видео в селенойде.
     * Метод проверяет наличие видео в течение 60 секунд с интервалом 5 секунд.
     * 
     * @throws RuntimeException если видео не готово к скачиванию в течение 60 секунд.
     */
    private void waitVideoFileDone() {
        for (int i = 0; i < 60; i++) { // Цикл ожидания
            if (RestAssured.given().when()
                    .get(buildVideoURL(sessionId)).statusCode() == 200) {
                return; // Если видео готово, выходим из метода
            }
            LOGGER.info("Ожидание подготовки видео файла для скачивания"); // Логирование ожидания
            Selenide.sleep(5000); // Ожидание 5 секунд перед следующей проверкой
        }
        throw new RuntimeException("Ошибка ожидания подготовки видео файла для скачивания"); // Обработка ошибки ожидания
    }
}