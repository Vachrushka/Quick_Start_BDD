package ru.lanit.at.assertion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;
import org.testng.collections.Maps;
import ru.lanit.at.utils.allure.AllureHelper;

import java.util.Map;

/**
 * Расширенный класс для выполнения мягких ассертов с дополнительной функциональностью.
 * Этот класс позволяет обрабатывать критические ошибки и интегрирован с Allure для отчётности.
 */
public class ExtendedAssert extends SoftAssert {
    private final static Logger LOGGER = LoggerFactory.getLogger(ExtendedAssert.class);
    private final Map<AssertionError, IAssert<?>> m_errors = Maps.newLinkedHashMap();
    private Boolean isCritical = false;

    /**
     * Устанавливает флаг критичности для последующих ассертов.
     * Если флаг установлен, при первой ошибке будет вызван метод assertAll().
     */
    public void setCritical() {
        isCritical = true;
    }

    /**
     * Выполняет ассерты и обрабатывает результаты.
     * Если ассерты проходят успешно, логируется успех.
     * В случае ошибки, она логируется, добавляется в список ошибок и устанавливается статус шага в Allure.
     * Если установлен флаг критичности, вызывается assertAll().
     *
     * @param a Ассерция, которую нужно проверить.
     */
    @Override
    protected void doAssert(IAssert<?> a) {
        onBeforeAssert(a);
        try {
            a.doAssert();
            onAssertSuccess(a);
            LOGGER.debug("Успешно проверено: [{}]", a.getActual());
        } catch (AssertionError ex) {
            LOGGER.error(ex.getMessage());
            onAssertFailure(a, ex);
            m_errors.put(ex, a);
            AllureHelper.setStepStatusBroken("SoftAssert:" + ex.getMessage());
            if (isCritical) {
                this.assertAll(); // Если критический, проверяем все ассерты
            }
        } finally {
            this.isCritical = false; // Сбрасываем флаг критичности после проверки
            onAfterAssert(a);
        }
    }

    /**
     * Проверяет все собранные ошибки.
     * Если есть ошибки, формирует сообщение об ошибках и выбрасывает AssertionError.
     * Если установлен флаг критичности, добавляет пометку [BLOCKER] к сообщению.
     */
    @Override
    public void assertAll() {
        if (!m_errors.isEmpty()) {
            StringBuilder sb = new StringBuilder("The following asserts failed:");
            boolean first = true;
            for (Map.Entry<AssertionError, IAssert<?>> ae : m_errors.entrySet()) {
                if (first) {
                    first = false;
                } else {
                    sb.append(",");
                }
                sb.append("\n\t");
                sb.append(ae.getKey().getMessage());
                ae.getKey().printStackTrace(); // Печатаем стек вызовов для отладки
            }
            if (isCritical) sb.append(" [BLOCKER]"); // Помечаем как блокирующую ошибку
            m_errors.clear(); // Очищаем список ошибок после обработки
            throw new AssertionError(sb.toString()); // Выбрасываем ошибку с сообщением
        }
    }

    /**
     * Очищает список ошибок.
     * Используется для сброса состояния после завершения теста или проверки.
     */
    public void flush() {
        m_errors.clear(); // Очищаем все собранные ошибки
    }
}