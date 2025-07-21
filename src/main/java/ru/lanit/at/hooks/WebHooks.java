package ru.lanit.at.hooks;

import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.lanit.at.utils.VideoSaveHelper;
import ru.lanit.at.utils.web.properties.Configurations;

import static ru.lanit.at.assertion.AssertsManager.getAssertsManager;

/**
 * Класс WebHooks содержит хуки для управления жизненным циклом тестов.
 * Он предоставляет методы для настройки окружения перед запуском теста
 * и для очистки ресурсов после завершения теста.
 */
public class WebHooks {
    private static final Logger LOGGER = LoggerFactory.getLogger(WebHooks.class);

    /**
     * Метод, который выполняется перед началом каждого сценария.
     * Здесь можно добавить логику для настройки окружения теста.
     *
     * @param scenario Сценарий, который будет выполняться.
     */
    @Before
    public void setup(Scenario scenario) {
        // Здесь можно добавить код для инициализации перед началом теста
    }

    /**
     * Метод, который выполняется после завершения каждого сценария.
     * Он закрывает веб-драйвер и прикрепляет видео, если это необходимо.
     */
    @After
    public void close() {
        // Проверяем, был ли запущен веб-драйвер
        if (WebDriverRunner.hasWebDriverStarted()) {
            // Получаем идентификатор сессии веб-драйвера
            String sessionId = ((RemoteWebDriver) WebDriverRunner.getWebDriver()).getSessionId().toString();
            LOGGER.info("Закрытие сессии драйвера");
            WebDriverRunner.closeWebDriver(); // Закрываем веб-драйвер
            attachVideo(sessionId); // Прикрепляем видео, если это необходимо
        }

        // Выполняем все мягкие ассерты и сбрасываем их
        getAssertsManager().softAssert().assertAll();
        getAssertsManager().softAssert().flush();
    }

    /**
     * Прикрепляет видео в Аллюр отчет при условии, что запускается с параметром remoteUrl.
     *
     * @param sessionId Идентификатор сессии веб-драйвера.
     */
    private void attachVideo(String sessionId) {
        // Создаем конфигурацию для получения параметров
        Configurations cf = ConfigFactory.create(Configurations.class
                , System.getProperties(),
                System.getenv());
        // Проверяем, установлен ли remoteURL и включено ли сохранение видео
        if (!cf.getRemoteURL().isEmpty() && cf.getEnableVideo()) {
            VideoSaveHelper vs = new VideoSaveHelper(sessionId, cf.getRemoteURL());
            vs.attachVideoFileRest(); // Прикрепляем видеофайл к отчету
            vs.deleteSelenoidVideoRest(); // Удаляем видеофайл из Selenoid
        }
    }
}