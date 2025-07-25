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
 * Хуки выполняются до и после каждого сценария в тестах Cucumber.
 */
public class WebHooks {
    private static final Logger LOGGER = LoggerFactory.getLogger(WebHooks.class);

    /**
     * Метод, выполняемый перед началом каждого сценария.
     * 
     * @param scenario Сценарий, который будет выполняться.
     */
    @Before
    public void setup(Scenario scenario) {
        // Здесь можно добавить код для инициализации перед началом сценария, если это необходимо.
    }

    /**
     * Метод, выполняемый после завершения каждого сценария.
     * Закрывает веб-драйвер и выполняет дополнительные действия, такие как
     * прикрепление видео и проверка утверждений.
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

        // Выполняем проверку всех мягких утверждений
        getAssertsManager().softAssert().assertAll();
        getAssertsManager().softAssert().flush();
    }

    /**
     * Прикрепляет видео в Аллюр отчет, если включена соответствующая настройка.
     * 
     * @param sessionId Идентификатор сессии веб-драйвера.
     */
    private void attachVideo(String sessionId) {
        // Создаем объект конфигурации для получения параметров
        Configurations cf = ConfigFactory.create(Configurations.class
                , System.getProperties(),
                System.getenv());
        // Проверяем, задан ли remoteUrl и включено ли сохранение видео
        if (!cf.getRemoteURL().isEmpty() && cf.getEnableVideo()) {
            VideoSaveHelper vs = new VideoSaveHelper(sessionId, cf.getRemoteURL());
            vs.attachVideoFileRest(); // Прикрепляем видео файл к отчету
            vs.deleteSelenoidVideoRest(); // Удаляем видео из Selenoid
        }
    }
}