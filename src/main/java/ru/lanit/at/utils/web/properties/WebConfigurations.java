package ru.lanit.at.utils.web.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс WebConfigurations представляет собой конфигурацию для веб-драйвера.
 * Он использует аннотации библиотеки Owner для загрузки конфигураций из различных источников.
 * 
 * @Config.LoadPolicy Указывает политику загрузки конфигурации.
 * @Config.Sources Определяет источники конфигурации, включая файлы свойств и системные переменные.
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:config/${browser}.properties", // Загружает конфигурацию из файла свойств для указанного браузера
        "classpath:config/chrome.properties", // Загружает конфигурацию по умолчанию для Chrome
        "system:properties", // Загружает системные свойства
        "system:env" // Загружает переменные окружения
})
public interface WebConfigurations extends Config {

    /**
     * Возвращает размер окна браузера для веб-драйвера.
     * 
     * @return размер окна браузера в формате "ширинаxвысота".
     */
    @Key("webdriver.browser.size")
    @DefaultValue("1920x1080")
    String webDriverBrowserSize();

    /**
     * Возвращает версию веб-драйвера.
     * 
     * @return версия веб-драйвера.
     */
    @Key("webdriver.version")
    @DefaultValue("")
    String webDriverVersion();

    /**
     * Возвращает имя браузера, используемого веб-драйвером.
     * 
     * @return имя браузера.
     */
    @Key("webdriver.browser.name")
    @DefaultValue("")
    String webDriverBrowserName();

    /**
     * Возвращает время ожидания в секундах для веб-драйвера.
     * 
     * @return время ожидания в секундах.
     */
    @Key("webdriver.timeoutSeconds")
    @DefaultValue("10")
    int webDriverTimeoutSeconds();

    /**
     * Возвращает время ожидания загрузки страницы в секундах.
     * 
     * @return время ожидания загрузки страницы в секундах.
     */
    @Key("webdriver.pageLoadTimeoutSeconds")
    @DefaultValue("120")
    int pageLoadTimeoutSeconds();

    /**
     * Указывает, включен ли VNC для Selenoid.
     * 
     * @return true, если VNC включен; false в противном случае.
     */
    @Key("selenoid.enableVNC")
    @DefaultValue("false")
    boolean enableVnc();

    /**
     * Возвращает время ожидания в миллисекундах для опроса.
     * 
     * @return время ожидания в миллисекундах.
     */
    @Key("polling.timeoutMs")
    @DefaultValue("200")
    int pollingTimeoutMs();

    /**
     * Возвращает пакет страниц, используемый в тестах.
     * 
     * @return имя пакета страниц.
     */
    @Key("pages.package")
    @DefaultValue("ru.lanit.at.pages")
    String pagesPackage();

    /**
     * Возвращает URL сайта.
     * 
     * @return URL сайта.
     */
    @Key("site_url")
    @DefaultValue("")
    String site_url();
}