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

/**
 * Помогает с прикреплением и удалением видеофайлов из селенойда в отчеты Allure.
 * Класс предоставляет методы для построения URL видеофайла, ожидания готовности видео и его прикрепления к отчету.
 * Также поддерживает удаление видеофайла после завершения теста.
 *
 * @author Имя разработчика
 * @version 1.0
 * @since 1.0
 */
public class VideoSaveHelper {

    /**
     * Логгер для записи информации и ошибок в процессе работы с видеофайлами.
     */
    private final static Logger LOGGER = LoggerFactory.getLogger(VideoSaveHelper.class);

    /**
     * Уникальный идентификатор сессии, используемый для определения видеофайла в селенойде.
     */
    private final String sessionId;

    /**
     * URL-адрес хаба селенойда, где хранятся видеофайлы.
     */
    private final String hubUrl;

    /**
     * Конструктор класса VideoSaveHelper.
     *
     * @param sessionId уникальный идентификатор сессии в селенойде
     * @param hubUrl    базовый URL хаба селенойда (например, "hub.lanit.ru")
     * @throws IllegalArgumentException если sessionId или hubUrl равны null
     */
    public VideoSaveHelper(String sessionId, String hubUrl) {
        if (sessionId == null || sessionId.isEmpty()) {
            throw new IllegalArgumentException("Сессионный идентификатор не может быть пустым или null");
        }
        if (hubUrl == null || hubUrl.isEmpty()) {
            throw new IllegalArgumentException("URL хаба селенойда не может быть пустым или null");
        }
        this.sessionId = sessionId;
        this.hubUrl = hubUrl;
    }

    /**
     * Прикрепляет видеофайл, сгенерированный в селенойде, к отчету Allure.
     * Метод ожидает, пока видео будет готово, и затем отправляет его в Allure через REST-запрос.
     *
     * @see AllureHelper#attachSelenoidVideo(String, java.io.InputStream)
     * @see #waitVideoFileDone()
     * @see #buildVideoURL(String)
     * @throws RuntimeException если возникает ошибка при получении видеофайла
     */
    public void attachVideoFileRest() {
        waitVideoFileDone();
        Response response = RestAssured.given().when()
                .get(buildVideoURL(sessionId));
        AllureHelper.attachSelenoidVideo("Video", response
                .then().extract().asInputStream());
    }

    /**
     * Удаляет видеофайл с хаба селенойда по идентификатору сессии.
     * Метод отправляет DELETE-запрос на удаление видеофайла.
     *
     * @throws RuntimeException если запрос на удаление не удался (например, ошибка сети или 5xx-ошибка)
     * @see #buildVideoURL(String)
     * @author Имя разработчика
     * @since 1.0
     */
    public void deleteSelenoidVideoRest() {
        try {
            given().delete(buildVideoURL(sessionId)).then().statusCode(200);
        } catch (Exception e) {
            LOGGER.warn("Произошла ошибка при удалении видео: " + e.getMessage(), e);
        }
    }

    /**
     * Строит полный URL для видеофайла по идентификатору сессии и базовому URL хаба.
     *
     * @param sessionId идентификатор сессии в селенойде
     * @return сформированный URL видеофайла в формате http://hubUrl/video/{sessionId}.mp4
     * @throws RuntimeException если не удалось создать корректный URL (например, ошибка в синтаксисе)
     * @see java.net.URI
     * @see java.net.URL
     */
    private URL buildVideoURL(String sessionId) {
        try {
            URI uri = new URI("http", hubUrl, "/video/" + sessionId + ".mp4", null, null);
            URL url = uri.toURL();
            LOGGER.info("URL для скачивания файла с видео = " + url);
            return url;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать URL для скачивания видео", e);
        }
    }

    /**
     * Ожидает, пока видеофайл в селенойде будет готов к скачиванию.
     * Проверяет доступность видео по URL каждые 5 секунд до достижения 60 попыток.
     * Если после 60 попыток видео не найдено, выбрасывается ошибка.
     *
     * @throws RuntimeException если видео не готово к скачиванию после 60 попыток
     * @see #buildVideoURL(String)
     * @see io.restassured.RestAssured#given()
     */
    private void waitVideoFileDone() {
        for (int i = 0; i < 60; i++) {
            if (RestAssured.given().when()
                    .get(buildVideoURL(sessionId)).statusCode() == 200) {
                return;
            }
            LOGGER.info("Ожидание подготовки видео файла для скачивания");
            Selenide.sleep(5000);
        }
        throw new RuntimeException("Ошибка ожидания подготовки видео файла для скачивания");
    }
}