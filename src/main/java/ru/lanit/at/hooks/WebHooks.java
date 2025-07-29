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
 * Класс WebHooks содержит хуки для настройки и завершения сессий веб-драйвера.
 * Он использует Cucumber для управления жизненным циклом тестов.
 */
public class WebHooks {
    private static final Logger LOGGER = LoggerFactory.getLogger(WebHooks.class);

    /**
     * Метод, выполняемый перед началом каждого сценария.
     * 
     * @param scenario сценарий, который будет выполняться
     */
    @Before
    public void setup(Scenario scenario) {
        // Здесь можно добавить код для настройки перед началом сценария
    }

    /**
     * Метод, выполняемый после завершения каждого сценария.
     * Закрывает веб-драйвер и выполняет завершающие действия.
     */
    @After
    public void close() {
        // Проверяем, запущен ли веб-драйвер
        if (WebDriverRunner.hasWebDriverStarted()) {
            String sessionId = ((RemoteWebDriver) WebDriverRunner.getWebDriver()).getSessionId().toString();
            LOGGER.info("Закрытие сессии драйвера");
            WebDriverRunner.closeWebDriver(); // Закрываем веб-драйвер
            attachVideo(sessionId); // Прикрепляем видео сессии
        }

        // Выполняем завершающие проверки
        getAssertsManager().softAssert().assertAll();
        getAssertsManager().softAssert().flush();
    }

    /**
     * Прикрепление видео в Аллюр отчет при условии запускать с параметром remoteUrl.
     * 
     * @param sessionId идентификатор сессии веб-драйвера
     */
    private void attachVideo(String sessionId) {
        // Создаем конфигурации из системных свойств и переменных окружения
        Configurations cf = ConfigFactory.create(Configurations.class
                , System.getProperties(),
                System.getenv());
        // Проверяем, задан ли remoteURL и включено ли сохранение видео
        if (!cf.getRemoteURL().isEmpty() && cf.getEnableVideo()) {
            VideoSaveHelper vs = new VideoSaveHelper(sessionId, cf.getRemoteURL());
            vs.attachVideoFileRest(); // Прикрепляем видеофайл
            vs.deleteSelenoidVideoRest(); // Удаляем видеофайл Selenoid
        }
    }
}