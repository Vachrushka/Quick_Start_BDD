package ru.lanit.at.utils.web.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс Configurations определяет конфигурационные параметры приложения.
 * Используется для загрузки настроек из различных источников, таких как файлы
 * свойств, системные свойства и переменные окружения.
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:config/configuration.properties", // Путь к файлу конфигурации
        "system:properties", // Системные свойства
        "system:env" // Переменные окружения
})
public interface Configurations extends Config {

    /**
     * Получает значение параметра "stand".
     * 
     * @return строка, представляющая stand, по умолчанию "GOOGLE".
     */
    @Key("stand")
    @DefaultValue("GOOGLE")
    String getStand();

    /**
     * Получает значение параметра "screen_after_step".
     * 
     * @return булево значение, указывающее, следует ли делать скриншот после шага,
     * по умолчанию false.
     */
    @Key("screen_after_step")
    @DefaultValue("false")
    boolean screenAfterStep();

    /**
     * Получает значение параметра "remoteUrl".
     * 
     * @return строка, представляющая URL удаленного сервера, по умолчанию пустая строка.
     */
    @Key("remoteUrl")
    @DefaultValue("")
    String getRemoteURL();

    /**
     * Получает значение параметра "enableVNC".
     * 
     * @return булево значение, указывающее, включен ли VNC, по умолчанию false.
     */
    @Key("enableVNC")
    @DefaultValue("false")
    boolean getEnableVNC();

    /**
     * Получает значение параметра "enableVideo".
     * 
     * @return булево значение, указывающее, включена ли запись видео, по умолчанию false.
     */
    @Key("enableVideo")
    @DefaultValue("false")
    boolean getEnableVideo();

    /**
     * Получает значение параметра "enableLog".
     * 
     * @return булево значение, указывающее, включено ли ведение логов, по умолчанию false.
     */
    @Key("enableLog")
    @DefaultValue("false")
    boolean getEnableLog();
}