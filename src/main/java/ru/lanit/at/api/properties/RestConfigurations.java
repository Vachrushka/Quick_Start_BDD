package ru.lanit.at.api.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс RestConfigurations определяет конфигурации для REST API.
 * Он использует библиотеку Owner для загрузки конфигурационных данных
 * из различных источников, таких как файлы свойств, системные свойства
 * и переменные окружения.
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:config/configuration.properties", // Путь к файлу конфигурации в classpath
        "system:properties", // Загрузка системных свойств
        "system:env" // Загрузка переменных окружения
})
public interface RestConfigurations extends Config {

    /**
     * Получает базовый URL для REST API.
     * 
     * @return базовый URL в виде строки. Если значение не задано, возвращает пустую строку.
     */
    @Key("baseUrl") // Ключ для получения значения из конфигурации
    @DefaultValue("") // Значение по умолчанию, если ключ не найден
    String getBaseUrl();

}