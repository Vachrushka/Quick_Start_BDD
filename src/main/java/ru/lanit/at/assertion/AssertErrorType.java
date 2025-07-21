// Перечисление типов ошибок утверждений
public enum AssertErrorType {

    // Мягкое утверждение
    SOFT_ASSERT("SoftAssert"),
    // Критическое утверждение
    CRITICAL_ASSERT("CriticalAssert");

    private String name; // Имя типа ошибки

    /**
     * Конструктор для создания типа ошибки утверждения.
     *
     * @param name имя типа ошибки
     */
    AssertErrorType(String name) {
        this.name = name;
    }

    /**
     * Получает имя типа ошибки.
     *
     * @return имя типа ошибки
     */
    public String getName() {
        return name;
    }
}