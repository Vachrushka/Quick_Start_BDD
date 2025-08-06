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
 * Utility helper class for handling video attachments in Allure reports and cleaning up Selenoid video files.
 *
 * <p>This helper encapsulates common operations such as attaching a video to an Allure report,
 * waiting for the video to become available in Selenoid, and deleting the video file from Selenoid.</p>
 *
 * @author
 * @version 1.0
 * @since 2023
 */
public class VideoSaveHelper {
    /**
     * Logger instance used for logging information and warnings during video operations.
     */
    private final static Logger LOGGER = LoggerFactory.getLogger(VideoSaveHelper.class);

    /**
     * Selenium session identifier used to locate the corresponding video file.
     */
    private final String sessionId;

    /**
     * Base URL of the Selenoid hub used to construct the video download link.
     */
    private final String hubUrl;

    /**
     * Creates a new {@code VideoSaveHelper} with the specified Selenium session ID and Selenoid hub URL.
     *
     * @param sessionId unique identifier of the Selenium session
     * @param hubUrl   base URL of the Selenoid hub
     */
    public VideoSaveHelper(String sessionId, String hubUrl) {
        this.sessionId = sessionId;
        this.hubUrl = hubUrl;
    }

    /**
     * Attaches the video file corresponding to the current Selenium session to the Allure report.
     *
     * <p>It first waits until the video file is available in Selenoid, then retrieves it via a REST
     * request and attaches the resulting input stream to Allure.</p>
     *
     * @throws RuntimeException if the video cannot be retrieved or attached
     */
    public void attachVideoFileRest() {
        waitVideoFileDone();
        Response response = RestAssured.given().when()
                .get(buildVideoURL(sessionId));
        AllureHelper.attachSelenoidVideo("Video", response
                .then().extract().asInputStream());
    }

    /**
     * Deletes the video file associated with the current Selenium session from the Selenoid hub.
     *
     * <p>Any exception during deletion is logged as a warning and suppressed to avoid
     * interrupting test execution.</p>
     *
     * @throws RuntimeException if the deletion fails with an unexpected HTTP status code
     */
    public void deleteSelenoidVideoRest() {
        try {
            given().delete(buildVideoURL(sessionId)).then().statusCode(200);
        } catch (Exception e) {
            LOGGER.warn("Произошла ошибка при удалении видео: " + e.getMessage());
        }
    }

    /**
     * Constructs a {@link URL} pointing to the video file for the specified session.
     *
     * @param sessionId identifier of the Selenium session whose video is requested
     * @return {@link URL} of the video file
     * @throws RuntimeException if the URL cannot be created
     */
    private URL buildVideoURL(String sessionId) {
        try {
            URI uri = new URI("http", hubUrl, "/video/" + sessionId + ".mp4", null, null);
            URL url = uri.toURL();
            LOGGER.info("URL для скачивания файла с видео  = " + url);
            return url;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать url для скачивания видео", e);
        }
    }

    /**
     * Waits until the video file becomes available in Selenoid.
     *
     * <p>The method polls the video URL up to 60 times, sleeping 5 seconds between attempts.
     * If the file is not ready after all attempts, a {@link RuntimeException} is thrown.</p>
     *
     * @throws RuntimeException if the video file is not ready within the timeout period
     */
    private void waitVideoFileDone() {
        for (int i = 0; i < 60; i++) {
            if (RestAssured.given().when()
                    .get(buildVideoURL(sessionId)).statusCode() == 200) {
                return;
            }
            // Log the waiting status and pause for 5 seconds before retrying
            LOGGER.info("Ожидание подготовки видео файла для скачивания");
            Selenide.sleep(5000);
        }
        throw new RuntimeException("Ошибка ожидания подготовки видео файла для скачивания");
    }
}