package ru.lanit.at.utils;

/**
 * Класс для хранения переменных теста.
 * Синтаксис переменных: %{var_name}%
 * Этот класс использует ThreadLocal для хранения переменных, 
 * что обеспечивает их изоляцию между потоками.
 */
public class ContextHolder {

    // Хранит переменные в контексте текущего потока
    private static final ThreadLocal<Map<String, Object>> THREAD = new ThreadLocal<>();

    /**
     * Получает карту переменных для текущего потока.
     * Если карта еще не создана, она инициализируется.
     *
     * @return карта переменных для текущего потока
     */
    private static Map<String, Object> getThread() {
        Map<String, Object> vault = THREAD.get();
        if (vault == null) {
            vault = new HashMap<>();
            THREAD.set(vault);
        }
        return vault;
    }

    /**
     * Возвращает карту переменных для текущего потока.
     *
     * @return карта переменных
     */
    public static Map<String, Object> asMap() {
        return getThread();
    }

    /**
     * Сохраняет значение в контексте текущего потока по заданному ключу.
     *
     * @param key   ключ для сохранения значения
     * @param value значение, которое нужно сохранить
     */
    public static void put(String key, Object value) {
        getThread().put(key, value);
    }

    /**
     * Заменяет переменные в тексте, если они присутствуют.
     * Если текст равен null, возвращается пустая строка.
     *
     * @param text текст, в котором нужно заменить переменные
     * @return текст с замененными переменными
     */
    public static String replaceVarsIfPresent(String text) {
        if (text == null) {
            return "";
        } else {
            // Использует утилиту для замены переменных в тексте
            return VariableUtil.replaceVars(text, asMap());
        }
    }

    /**
     * Получает значение из контекста текущего потока по заданному ключу.
     *
     * @param key ключ, по которому нужно получить значение
     * @param <T> тип значения
     * @return значение, соответствующее ключу, или null, если ключ не найден
     */
    public static <T> T getValue(String key) {
        return (T) getThread().get(key);
    }

    /**
     * Удаляет значение из контекста текущего потока по заданному ключу.
     *
     * @param key ключ, по которому нужно удалить значение
     * @param <T> тип значения
     * @return удаленное значение, или null, если ключ не найден
     */
    public static <T> T remove(String key) {
        return (T) getThread().remove(key);
    }
}