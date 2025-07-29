package ru.lanit.at.utils.web.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс Configurations определяет конфигурационные параметры, 
 * которые могут быть загружены из различных источников, таких как 
 * файлы свойств, системные свойства и переменные окружения.
 * 
 * @author [Ваше имя]
 * @version 1.0
 * @since [Дата создания]
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:config/configuration.properties", // Путь к файлу свойств в classpath
        "system:properties", // Загружает системные свойства
        "system:env" // Загружает переменные окружения
})
public interface Configurations extends Config {

    /**
     * Получает значение параметра "stand".
     * 
     * @return значение параметра "stand", по умолчанию "GOOGLE"
     */
    @Key("stand")
    @DefaultValue("GOOGLE")
    String getStand();

    /**
     * Получает значение параметра "screen_after_step".
     * 
     * @return значение параметра "screen_after_step", по умолчанию false
     */
    @Key("screen_after_step")
    @DefaultValue("false")
    boolean screenAfterStep();

    /**
     * Получает значение параметра "remoteUrl".
     * 
     * @return значение параметра "remoteUrl", по умолчанию пустая строка
     */
    @Key("remoteUrl")
    @DefaultValue("")
    String getRemoteURL();

    /**
     * Получает значение параметра "enableVNC".
     * 
     * @return значение параметра "enableVNC", по умолчанию false
     */
    @Key("enableVNC")
    @DefaultValue("false")
    boolean getEnableVNC();

    /**
     * Получает значение параметра "enableVideo".
     * 
     * @return значение параметра "enableVideo", по умолчанию false
     */
    @Key("enableVideo")
    @DefaultValue("false")
    boolean getEnableVideo();

    /**
     * Получает значение параметра "enableLog".
     * 
     * @return значение параметра "enableLog", по умолчанию false
     */
    @Key("enableLog")
    @DefaultValue("false")
    boolean getEnableLog();

}