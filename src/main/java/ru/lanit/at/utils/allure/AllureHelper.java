package ru.lanit.at.utils.allure;

import io.qameta.allure.Allure;
import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.model.Status;
import io.qameta.allure.model.StepResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.lanit.at.utils.Sleep;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static io.qameta.allure.Allure.getLifecycle;

/**
 * Утилитный класс для работы с Allure.
 * Предоставляет методы для создания шагов, прикрепления скриншотов, текстовых файлов и видео.
 */
public class AllureHelper {
    private final static Logger LOGGER = LoggerFactory.getLogger(Sleep.class); // Логгер для класса Sleep
    private static ThreadLocal<AllureLifecycle> threadLocal = new ThreadLocal<>(); // Локальная переменная для хранения AllureLifecycle

    /**
     * Устанавливает AllureLifecycle для текущего потока выполнения.
     * Используется при запуске фреймворка как веб-сервиса.
     *
     * @param allureLifecycle экземпляр AllureLifecycle для установки
     */
    public static void setLifecycle(AllureLifecycle allureLifecycle) {
        threadLocal.set(allureLifecycle);
    }

    /**
     * Прикрепляет скриншот к отчету Allure.
     *
     * @param name  имя прикрепляемого скриншота
     * @param bytes массив байтов, представляющий скриншот
     */
    public static void attachScreenShot(String name, byte[] bytes) {
        get().addAttachment(name, "image/png", "png", bytes);
    }

    /**
     * Прикрепляет текстовый файл к отчету Allure.
     *
     * @param name имя прикрепляемого текстового файла
     * @param text текст, который будет записан в файл
     */
    public static void attachTxt(String name, String text) {
        get().addAttachment(name, "text/plain", "txt", text.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Прикрепляет исходный код страницы к отчету Allure.
     *
     * @param bytes массив байтов, представляющий исходный код страницы
     */
    public static void attachPageSource(byte[] bytes) {
        get().addAttachment("Page source", "text/html", "html", bytes);
    }

    /**
     * Устанавливает статус шага как "сломанный" с заданным описанием.
     *
     * @param description описание шага
     */
    public static void setStepStatusBroken(String description) {
        get().updateStep(stepResult -> stepResult.setDescription(description));
    }

    /**
     * Добавляет шаг в отчет Allure с информацией о выполнении.
     *
     * @param stepName имя шага
     */
    public static void addInfoAllureStep(String stepName) {
        String uuid = UUID.randomUUID().toString(); // Генерация уникального идентификатора для шага
        createAllureStep(uuid, stepName, Status.PASSED); // Создание шага с статусом "пройден"
        LOGGER.info("выполняется шаг : \"" + stepName + "\""); // Логирование выполнения шага
        stopAllureStep(uuid); // Остановка шага
    }

    /**
     * Добавляет шаг в отчет Allure с информацией о выполнении, используя заданный UUID.
     *
     * @param uuid     уникальный идентификатор шага
     * @param stepName имя шага
     */
    public static void addInfoAllureStep(String uuid, String stepName) {
        createAllureStep(uuid, stepName, Status.PASSED); // Создание шага с статусом "пройден"
        LOGGER.info("выполняется шаг : \"" + stepName + "\""); // Логирование выполнения шага
        stopAllureStep(uuid); // Остановка шага
    }

    /**
     * Добавляет шаг в отчет Allure с информацией о сбое.
     *
     * @param stepName   имя шага
     * @param textMessage сообщение об ошибке
     */
    public static void addBrokenAllureStep(String stepName, String textMessage) {
        String uuid = UUID.randomUUID().toString(); // Генерация уникального идентификатора для шага
        stepName = stepName + " [" + textMessage + "]"; // Добавление сообщения об ошибке к имени шага
        createAllureStep(uuid, stepName, Status.BROKEN); // Создание шага с статусом "сломанный"
        stopAllureStep(uuid); // Остановка шага
    }

    /**
     * Создает шаг в отчет Allure с заданным родительским UUID, UUID, именем шага и статусом.
     *
     * @param parentUuid UUID родительского шага
     * @param uuid       UUID шага
     * @param stepName   имя шага
     * @param status     статус шага
     */
    public static void createAllureStep(String parentUuid, String uuid, String stepName, Status status) {
        LOGGER.info("Создание аллюр шага с именем :" + stepName); // Логирование создания шага
        StepResult stepResult = new StepResult(); // Создание нового результата шага
        stepResult.setName(stepName) // Установка имени шага
                .setStatus(status); // Установка статуса шага
        get().startStep(parentUuid, uuid, stepResult); // Начало шага
    }

    /**
     * Создает шаг в отчет Allure с UUID и именем шага и статусом.
     *
     * @param uuid     UUID шага
     * @param stepName имя шага
     * @param status   статус шага
     */
    public static void createAllureStep(String uuid, String stepName, Status status) {
        LOGGER.info("Создание аллюр шага с именем :" + stepName); // Логирование создания шага
        StepResult stepResult = new StepResult(); // Создание нового результата шага
        stepResult.setName(stepName) // Установка имени шага
                .setStatus(status); // Установка статуса шага
        get().startStep(uuid, stepResult); // Начало шага
    }

    /**
     * Останавливает шаг в отчет Allure по заданному UUID.
     *
     * @param uuid UUID шага
     */
    public static void stopAllureStep(String uuid) {
        get().stopStep(uuid); // Остановка шага
    }

    /**
     * Прикрепляет видео Selenoid к отчету Allure.
     *
     * @param name имя прикрепляемого видео
     * @param is   InputStream видео
     */
    public static void attachSelenoidVideo(String name, InputStream is) {
        Allure.getLifecycle().addAttachment(name, "video/mp4", "mp4", is); // Прикрепление видео
    }

    /**
     * Получает текущий экземпляр AllureLifecycle.
     *
     * @return текущий экземпляр AllureLifecycle
     */
    private static AllureLifecycle get() {
        return getLifecycle(); // Получение текущего экземпляра AllureLifecycle
    }
}