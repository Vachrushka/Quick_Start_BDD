package ru.lanit.at.assertion;

/**
 * Перечисление типов ошибок утверждений.
 * 
 * Это перечисление определяет два типа ошибок: 
 * SoftAssert и CriticalAssert. Каждый тип имеет 
 * соответствующее имя, которое может быть использовано 
 * для отображения или логирования.
 */
public enum AssertErrorType {

    /**
     * Тип ошибки для мягкого утверждения.
     */
    SOFT_ASSERT("SoftAssert"),

    /**
     * Тип ошибки для критического утверждения.
     */
    CRITICAL_ASSERT("CriticalAssert");

    private String name; // Имя типа ошибки

    /**
     * Конструктор для создания типа ошибки с заданным именем.
     *
     * @param name Имя типа ошибки.
     */
    AssertErrorType(String name) {
        this.name = name; // Инициализация имени типа ошибки
    }

    /**
     * Получает имя типа ошибки.
     *
     * @return Имя типа ошибки.
     */
    public String getName() {
        return name; // Возвращает имя типа ошибки
    }
}