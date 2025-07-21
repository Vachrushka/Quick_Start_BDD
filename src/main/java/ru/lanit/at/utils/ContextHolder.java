package ru.lanit.at.utils;

/**
 * Класс для хранения переменных теста.
 * Синтаксис %{var_name}%
 * Этот класс использует ThreadLocal для хранения переменных,
 * что позволяет каждому потоку иметь свою собственную копию переменных.
 */
public class ContextHolder {

    // Хранилище переменных для каждого потока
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
     * Добавляет переменную в карту переменных текущего потока.
     *
     * @param key   ключ переменной
     * @param value значение переменной
     */
    public static void put(String key, Object value) {
        getThread().put(key, value);
    }

    /**
     * Заменяет переменные в тексте, если они присутствуют.
     * Если текст равен null, возвращает пустую строку.
     *
     * @param text текст с переменными
     * @return текст с замененными переменными
     */
    public static String replaceVarsIfPresent(String text) {
        if (text == null) {
            return "";
        } else {
            return VariableUtil.replaceVars(text, asMap());
        }
    }

    /**
     * Получает значение переменной по ключу из карты переменных текущего потока.
     *
     * @param key ключ переменной
     * @param <T> тип значения
     * @return значение переменной или null, если переменная не найдена
     */
    public static <T> T getValue(String key) {
        return (T) getThread().get(key);
    }

    /**
     * Удаляет переменную по ключу из карты переменных текущего потока.
     *
     * @param key ключ переменной
     * @param <T> тип значения
     * @return удаленное значение переменной или null, если переменная не найдена
     */
    public static <T> T remove(String key) {
        return (T) getThread().remove(key);
    }
}