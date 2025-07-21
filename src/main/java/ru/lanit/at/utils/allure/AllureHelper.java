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
 * Предоставляет методы для создания шагов, прикрепления файлов и управления состоянием шагов.
 */
public class AllureHelper {
    private final static Logger LOGGER = LoggerFactory.getLogger(Sleep.class);
    private static ThreadLocal<AllureLifecycle> threadLocal = new ThreadLocal<>();

    /**
     * Устанавливает AllureLifecycle для текущего потока выполнения.
     * Используется при запуске фреймворка, как веб-сервиса.
     *
     * @param allureLifecycle экземпляр AllureLifecycle для установки
     */
    public static void setLifecycle(AllureLifecycle allureLifecycle) {
        threadLocal.set(allureLifecycle);
    }

    /**
     * Прикрепляет скриншот к отчету Allure.
     *
     * @param name  имя прикрепляемого файла
     * @param bytes байтовый массив изображения
     */
    public static void attachScreenShot(String name, byte[] bytes) {
        get().addAttachment(name, "image/png", "png", bytes);
    }

    /**
     * Прикрепляет текстовый файл к отчету Allure.
     *
     * @param name имя прикрепляемого файла
     * @param text текст для прикрепления
     */
    public static void attachTxt(String name, String text) {
        get().addAttachment(name, "text/plain", "txt", text.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Прикрепляет исходный код страницы к отчету Allure.
     *
     * @param bytes байтовый массив исходного кода страницы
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
     * Добавляет шаг в отчет Allure с информацией о его выполнении.
     *
     * @param stepName имя шага
     */
    public static void addInfoAllureStep(String stepName) {
        String uuid = UUID.randomUUID().toString();
        createAllureStep(uuid, stepName, Status.PASSED);
        LOGGER.info("выполняется шаг : \"" + stepName + "\"");
        stopAllureStep(uuid);
    }

    /**
     * Добавляет шаг в отчет Allure с информацией о его выполнении, используя заданный UUID.
     *
     * @param uuid     уникальный идентификатор шага
     * @param stepName имя шага
     */
    public static void addInfoAllureStep(String uuid, String stepName) {
        createAllureStep(uuid, stepName, Status.PASSED);
        LOGGER.info("выполняется шаг : \"" + stepName + "\"");
        stopAllureStep(uuid);
    }

    /**
     * Добавляет шаг в отчет Allure с статусом "сломанный" и заданным сообщением.
     *
     * @param stepName   имя шага
     * @param textMessage сообщение об ошибке
     */
    public static void addBrokenAllureStep(String stepName, String textMessage) {
        String uuid = UUID.randomUUID().toString();
        stepName = stepName + " [" + textMessage + "]";
        createAllureStep(uuid, stepName, Status.BROKEN);
        stopAllureStep(uuid);
    }

    /**
     * Создает шаг в отчет Allure с заданным именем и статусом.
     *
     * @param parentUuid уникальный идентификатор родительского шага
     * @param uuid       уникальный идентификатор шага
     * @param stepName   имя шага
     * @param status     статус шага
     */
    public static void createAllureStep(String parentUuid, String uuid, String stepName, Status status) {
        LOGGER.info("Создание аллюр шага с именем :" + stepName);
        StepResult stepResult = new StepResult();
        stepResult.setName(stepName)
                .setStatus(status);
        get().startStep(parentUuid, uuid, stepResult);
    }

    /**
     * Создает шаг в отчет Allure с заданным именем и статусом.
     *
     * @param uuid     уникальный идентификатор шага
     * @param stepName имя шага
     * @param status   статус шага
     */
    public static void createAllureStep(String uuid, String stepName, Status status) {
        LOGGER.info("Создание аллюр шага с именем :" + stepName);
        StepResult stepResult = new StepResult();
        stepResult.setName(stepName)
                .setStatus(status);
        get().startStep(uuid, stepResult);
    }

    /**
     * Останавливает шаг в отчете Allure по заданному UUID.
     *
     * @param uuid уникальный идентификатор шага
     */
    public static void stopAllureStep(String uuid) {
        get().stopStep(uuid);
    }

    /**
     * Прикрепляет видео Selenoid к отчету Allure.
     *
     * @param name имя прикрепляемого файла
     * @param is   поток ввода для видео
     */
    public static void attachSelenoidVideo(String name, InputStream is) {
        Allure.getLifecycle().addAttachment(name, "video/mp4", "mp4", is);
    }

    /**
     * Получает текущий экземпляр AllureLifecycle.
     *
     * @return текущий экземпляр AllureLifecycle
     */
    private static AllureLifecycle get() {
        return getLifecycle();
    }
}