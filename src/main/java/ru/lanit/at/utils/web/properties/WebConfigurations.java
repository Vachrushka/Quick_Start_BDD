package ru.lanit.at.utils.web.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс для конфигурации веб-драйвера.
 * 
 * Этот интерфейс использует библиотеку Owner для загрузки конфигурационных 
 * параметров из различных источников, таких как файлы свойств и системные 
 * переменные окружения. Конфигурации могут быть объединены для обеспечения 
 * гибкости и удобства.
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:config/${browser}.properties", // Загружает конфигурацию для указанного браузера
        "classpath:config/chrome.properties", // Загружает конфигурацию по умолчанию для Chrome
        "system:properties", // Загружает системные свойства
        "system:env" // Загружает переменные окружения
})
public interface WebConfigurations extends Config {

    /**
     * Возвращает размер окна браузера для веб-драйвера.
     * 
     * @return размер окна в формате "ширинаxвысота", по умолчанию "1920x1080"
     */
    @Key("webdriver.browser.size")
    @DefaultValue("1920x1080")
    String webDriverBrowserSize();

    /**
     * Возвращает версию веб-драйвера.
     * 
     * @return версия веб-драйвера, по умолчанию пустая строка
     */
    @Key("webdriver.version")
    @DefaultValue("")
    String webDriverVersion();

    /**
     * Возвращает имя браузера, используемого веб-драйвером.
     * 
     * @return имя браузера, по умолчанию пустая строка
     */
    @Key("webdriver.browser.name")
    @DefaultValue("")
    String webDriverBrowserName();

    /**
     * Возвращает таймаут для веб-драйвера в секундах.
     * 
     * @return таймаут в секундах, по умолчанию 10 секунд
     */
    @Key("webdriver.timeoutSeconds")
    @DefaultValue("10")
    int webDriverTimeoutSeconds();

    /**
     * Возвращает таймаут загрузки страницы в секундах.
     * 
     * @return таймаут загрузки страницы в секундах, по умолчанию 120 секунд
     */
    @Key("webdriver.pageLoadTimeoutSeconds")
    @DefaultValue("120")
    int pageLoadTimeoutSeconds();

    /**
     * Указывает, включен ли VNC для Selenoid.
     * 
     * @return true, если VNC включен, иначе false; по умолчанию false
     */
    @Key("selenoid.enableVNC")
    @DefaultValue("false")
    boolean enableVnc();

    /**
     * Возвращает таймаут для опроса в миллисекундах.
     * 
     * @return таймаут в миллисекундах, по умолчанию 200 мс
     */
    @Key("polling.timeoutMs")
    @DefaultValue("200")
    int pollingTimeoutMs();

    /**
     * Возвращает пакет страниц для веб-драйвера.
     * 
     * @return пакет страниц, по умолчанию "ru.lanit.at.pages"
     */
    @Key("pages.package")
    @DefaultValue("ru.lanit.at.pages")
    String pagesPackage();

    /**
     * Возвращает URL сайта.
     * 
     * @return URL сайта, по умолчанию пустая строка
     */
    @Key("site_url")
    @DefaultValue("")
    String site_url();
}