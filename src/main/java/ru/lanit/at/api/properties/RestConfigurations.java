package ru.lanit.at.api.properties;

import org.aeonbits.owner.Config;

/**
 * Интерфейс для конфигурации REST API.
 * Использует библиотеку Owner для загрузки конфигурационных параметров.
 * 
 * @author Ваше Имя
 * @version 1.0
 * @since 2023-10-01
 */
@Config.LoadPolicy(Config.LoadType.MERGE) // Указывает политику загрузки конфигурации
@Config.Sources({ // Определяет источники конфигурации
        "classpath:config/configuration.properties", // Путь к файлу конфигурации в classpath
        "system:properties", // Загружает системные свойства
        "system:env" // Загружает переменные окружения
})
public interface RestConfigurations extends Config {

    /**
     * Получает базовый URL для REST API.
     * 
     * @return базовый URL в виде строки. Если не задан, возвращает пустую строку.
     */
    @Key("baseUrl") // Указывает ключ для получения значения
    @DefaultValue("") // Указывает значение по умолчанию
    String getBaseUrl(); // Метод для получения базового URL

}