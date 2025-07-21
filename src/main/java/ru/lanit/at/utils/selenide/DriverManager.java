package ru.lanit.at.utils.selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.FileDownloadMode;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.selenide.AllureSelenide;
import org.aeonbits.owner.ConfigFactory;
import ru.lanit.at.utils.ErrorMessage;
import ru.lanit.at.utils.Stand;
import ru.lanit.at.utils.web.pagecontext.Environment;
import ru.lanit.at.utils.web.properties.Configurations;
import ru.lanit.at.utils.web.properties.WebConfigurations;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Класс DriverManager управляет настройкой и запуском веб-драйвера.
 */
public class DriverManager {

    /**
     * Запускает веб-драйвер, если он еще не был запущен.
     */
    public static void startDriver() {
        if (!WebDriverRunner.hasWebDriverStarted()) {
            createDriver();
        }
    }

    /**
     * Создает и настраивает веб-драйвер в зависимости от конфигурации.
     * Если указана удаленная URL, настраивается удаленный драйвер.
     * В противном случае настраивается локальный драйвер в зависимости от выбранного браузера.
     */
    private static void createDriver() {
        Configurations cf = ConfigFactory.create(Configurations.class
                , System.getProperties(),
                System.getenv());

        WebConfigurations cfg = ConfigFactory.create(WebConfigurations.class
                , System.getProperties(),
                System.getenv());

        // Добавление слушателя для Allure Selenide для сохранения скриншотов и исходного кода страницы
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
        );

        // Проверка на наличие удаленного URL для настройки удаленного драйвера
        if (!cf.getRemoteURL().isEmpty()) {
            Configuration.remote = "http://" + cf.getRemoteURL() + "/wd/hub";
            Map<String, Boolean> options = new HashMap<>();
            options.put("enableVNC", cf.getEnableVNC());
            options.put("enableVideo", cf.getEnableVideo());
            options.put("enableLog", cf.getEnableLog());
            Configuration.browserCapabilities.setCapability("selenoid:options", options);
            Configuration.browserCapabilities.setCapability("sessionTimeout", "30m");
            Configuration.fileDownload = FileDownloadMode.FOLDER;
        } else {
            // Настройка локального драйвера в зависимости от выбранного браузера
            switch (cfg.webDriverBrowserName()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    break;
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    break;
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    break;
                default: {
                    throw new IllegalArgumentException(String.format(ErrorMessage.BROWSER_NOT_SUPPORTED, cfg.webDriverBrowserName()));
                }
            }
        }

        // Установка конфигурации для браузера
        Configuration.browser = cfg.webDriverBrowserName();
        Configuration.browserSize = cfg.webDriverBrowserSize();
        Configuration.browserVersion = cfg.webDriverVersion();
        Configuration.savePageSource = true;
        Configuration.screenshots = true;
        Configuration.webdriverLogsEnabled = false;
        Configuration.timeout = TimeUnit.SECONDS.toMillis(cfg.webDriverTimeoutSeconds());
        Configuration.pageLoadTimeout = TimeUnit.SECONDS.toMillis(cfg.pageLoadTimeoutSeconds());
        Configuration.pollingInterval = cfg.pollingTimeoutMs();
        Configuration.reportsFolder = System.getProperty("selenide.report.folder");
        Configuration.downloadsFolder = System.getProperty("selenide.download.folder");
        Environment.initPages(cfg.pagesPackage());
    }

    /**
     * Запускает приложение, открывая URL, соответствующий текущему стенду.
     */
    public static void startApp() {
        Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
                System.getenv());
        String standParam = conf.getStand();
        Stand stand = Stand.getByName(standParam);
        Selenide.open("https://" + stand.getUrlPath());
    }
}