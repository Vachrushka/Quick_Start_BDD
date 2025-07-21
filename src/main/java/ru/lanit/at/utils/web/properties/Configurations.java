package ru.lanit.at.utils.web.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс Configurations используется для загрузки конфигурационных параметров
 * из различных источников, таких как файлы свойств, системные свойства и переменные окружения.
 * Он наследует функциональность от библиотеки Owner для работы с конфигурациями.
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:config/configuration.properties",
        "system:properties",
        "system:env"
})
public interface Configurations extends Config {

    /**
     * Получает значение параметра "stand".
     * 
     * @return строковое значение, представляющее stand, по умолчанию "GOOGLE".
     */
    @Key("stand")
    @DefaultValue("GOOGLE")
    String getStand();

    /**
     * Указывает, следует ли делать скриншот после каждого шага.
     * 
     * @return true, если скриншот должен быть сделан, иначе false. По умолчанию false.
     */
    @Key("screen_after_step")
    @DefaultValue("false")
    boolean screenAfterStep();

    /**
     * Получает URL для удаленного подключения.
     * 
     * @return строковое значение URL, по умолчанию пустая строка.
     */
    @Key("remoteUrl")
    @DefaultValue("")
    String getRemoteURL();

    /**
     * Указывает, включен ли VNC.
     * 
     * @return true, если VNC включен, иначе false. По умолчанию false.
     */
    @Key("enableVNC")
    @DefaultValue("false")
    boolean getEnableVNC();

    /**
     * Указывает, включена ли запись видео.
     * 
     * @return true, если запись видео включена, иначе false. По умолчанию false.
     */
    @Key("enableVideo")
    @DefaultValue("false")
    boolean getEnableVideo();

    /**
     * Указывает, включено ли ведение логов.
     * 
     * @return true, если ведение логов включено, иначе false. По умолчанию false.
     */
    @Key("enableLog")
    @DefaultValue("false")
    boolean getEnableLog();
}