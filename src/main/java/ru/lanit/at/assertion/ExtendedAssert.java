package ru.lanit.at.assertion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;
import org.testng.collections.Maps;
import ru.lanit.at.utils.allure.AllureHelper;

import java.util.Map;

/**
 * Расширенный класс для выполнения ассертов с возможностью обработки критических ошибок.
 * Наследуется от класса SoftAssert.
 */
public class ExtendedAssert extends SoftAssert {
    private final static Logger LOGGER = LoggerFactory.getLogger(ExtendedAssert.class); // Логгер для записи сообщений
    private final Map<AssertionError, IAssert<?>> m_errors = Maps.newLinkedHashMap(); // Хранит ошибки ассертов
    private Boolean isCritical = false; // Флаг, указывающий, является ли ассерция критической

    /**
     * Устанавливает флаг критической ассерции.
     * При вызове метода assertAll() будет выброшено исключение, если есть ошибки.
     */
    public void setCritical() {
        isCritical = true; // Устанавливаем флаг критической ассерции
    }

    /**
     * Выполняет ассерцию, обрабатывая возможные ошибки.
     *
     * @param a Ассерция, которую необходимо выполнить.
     */
    @Override
    protected void doAssert(IAssert<?> a) {
        onBeforeAssert(a); // Вызываем метод перед выполнением ассерции
        try {
            a.doAssert(); // Выполняем ассерцию
            onAssertSuccess(a); // Вызываем метод при успешной ассерции
            LOGGER.debug("Успешно проверено: [{}]", a.getActual()); // Логируем успешный результат
        } catch (AssertionError ex) {
            LOGGER.error(ex.getMessage()); // Логируем сообщение об ошибке
            onAssertFailure(a, ex); // Вызываем метод при неудачной ассерции
            m_errors.put(ex, a); // Сохраняем ошибку и ассерцию в мапу
            AllureHelper.setStepStatusBroken("SoftAssert:" + ex.getMessage()); // Устанавливаем статус шага в Allure
            if (isCritical) {
                this.assertAll(); // Если ассерция критическая, проверяем все ассерции
            }
        } finally {
            this.isCritical = false; // Сбрасываем флаг критической ассерции
            onAfterAssert(a); // Вызываем метод после выполнения ассерции
        }
    }

    /**
     * Проверяет все ассерции и выбрасывает исключение, если есть ошибки.
     *
     * @throws AssertionError Если есть ошибки ассерций.
     */
    @Override
    public void assertAll() {
        if (!m_errors.isEmpty()) { // Проверяем, есть ли ошибки
            StringBuilder sb = new StringBuilder("The following asserts failed:"); // Сообщение об ошибках
            boolean first = true; // Флаг для форматирования вывода
            for (Map.Entry<AssertionError, IAssert<?>> ae : m_errors.entrySet()) { // Проходим по всем ошибкам
                if (first) {
                    first = false; // Устанавливаем флаг в false после первой итерации
                } else {
                    sb.append(","); // Добавляем запятую между ошибками
                }
                sb.append("\n\t"); // Перенос строки для форматирования
                sb.append(ae.getKey().getMessage()); // Добавляем сообщение об ошибке
                ae.getKey().printStackTrace(); // Печатаем стек вызовов ошибки
            }
            if (isCritical) sb.append(" [BLOCKER]"); // Добавляем пометку, если ассерция критическая
            m_errors.clear(); // Очищаем список ошибок
            throw new AssertionError(sb.toString()); // Выбрасываем исключение с сообщением об ошибках
        }
    }

    /**
     * Очищает все сохраненные ошибки ассерций.
     */
    public void flush() {
        m_errors.clear(); // Очищаем список ошибок
    }
}