package ru.lanit.at.utils.selenide;

/**
 * Класс DriverManager управляет настройкой и запуском веб-драйвера для автоматизации тестирования.
 */
public class DriverManager {

    /**
     * Запускает веб-драйвер, если он еще не запущен.
     * Если веб-драйвер уже запущен, метод ничего не делает.
     */
    public static void startDriver() {
        if (!WebDriverRunner.hasWebDriverStarted()) {
            createDriver(); // Создание веб-драйвера, если он не запущен
        }
    }

    /**
     * Создает и настраивает веб-драйвер на основе конфигураций.
     * Устанавливает параметры для удаленного запуска, если указаны.
     * Настраивает возможности браузера и параметры загрузки.
     */
    private static void createDriver() {
        // Создание конфигураций из системных свойств и переменных окружения
        Configurations cf = ConfigFactory.create(Configurations.class
                , System.getProperties(),
                System.getenv());

        // Создание веб-конфигураций
        WebConfigurations cfg = ConfigFactory.create(WebConfigurations.class
                , System.getProperties(),
                System.getenv());

        // Добавление слушателя для Allure Selenide для отчетности
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true) // Включение скриншотов
                .savePageSource(true) // Сохранение исходного кода страницы
        );

        // Проверка на наличие удаленного URL для запуска
        if (!cf.getRemoteURL().isEmpty()) {
            Configuration.remote = "http://" + cf.getRemoteURL() + "/wd/hub"; // Установка удаленного URL
            Map<String, Boolean> options = new HashMap<>();
            options.put("enableVNC", cf.getEnableVNC()); // Включение VNC
            options.put("enableVideo", cf.getEnableVideo()); // Включение видео
            options.put("enableLog", cf.getEnableLog()); // Включение логирования
            Configuration.browserCapabilities.setCapability("selenoid:options", options); // Установка возможностей браузера
            Configuration.browserCapabilities.setCapability("sessionTimeout", "30m"); // Установка таймаута сессии
            Configuration.fileDownload = FileDownloadMode.FOLDER; // Установка режима загрузки файлов
        } else {
            // Настройка драйвера в зависимости от выбранного браузера
            switch (cfg.webDriverBrowserName()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup(); // Настройка драйвера Chrome
                    break;
                case "firefox":
                    WebDriverManager.firefoxdriver().setup(); // Настройка драйвера Firefox
                    break;
                case "edge":
                    WebDriverManager.edgedriver().setup(); // Настройка драйвера Edge
                    break;
                default: {
                    // Выбрасывание исключения, если браузер не поддерживается
                    throw new IllegalArgumentException(String.format(ErrorMessage.BROWSER_NOT_SUPPORTED, cfg.webDriverBrowserName()));
                }
            }
        }

        // Установка конфигураций браузера
        Configuration.browser = cfg.webDriverBrowserName(); // Установка имени браузера
        Configuration.browserSize = cfg.webDriverBrowserSize(); // Установка размера окна браузера
        Configuration.browserVersion = cfg.webDriverVersion(); // Установка версии браузера
        Configuration.savePageSource = true; // Включение сохранения исходного кода страницы
        Configuration.screenshots = true; // Включение скриншотов
        Configuration.webdriverLogsEnabled = false; // Отключение логов веб-драйвера
        Configuration.timeout = TimeUnit.SECONDS.toMillis(cfg.webDriverTimeoutSeconds()); // Установка таймаута
        Configuration.pageLoadTimeout = TimeUnit.SECONDS.toMillis(cfg.pageLoadTimeoutSeconds()); // Установка таймаута загрузки страницы
        Configuration.pollingInterval = cfg.pollingTimeoutMs(); // Установка интервала опроса
        Configuration.reportsFolder = System.getProperty("selenide.report.folder"); // Установка папки для отчетов
        Configuration.downloadsFolder = System.getProperty("selenide.download.folder"); // Установка папки для загрузок
        Environment.initPages(cfg.pagesPackage()); // Инициализация страниц на основе конфигурации
    }

    /**
     * Запускает приложение, открывая URL, основанный на параметрах конфигурации.
     * 
     * @throws IllegalArgumentException если указанный стенд не поддерживается.
     */
    public static void startApp() {
        // Создание конфигураций из системных свойств и переменных окружения
        Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
                System.getenv());
        String standParam = conf.getStand(); // Получение параметра стенда
        Stand stand = Stand.getByName(standParam); // Получение стенда по имени
        Selenide.open("https://" + stand.getUrlPath()); // Открытие URL стенда
    }
}