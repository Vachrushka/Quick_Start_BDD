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
 * Этот класс позволяет обрабатывать критические ошибки и интегрируется с Allure для отчетности.
 */
public class ExtendedAssert extends SoftAssert {
    private final static Logger LOGGER = LoggerFactory.getLogger(ExtendedAssert.class);
    private final Map<AssertionError, IAssert<?>> m_errors = Maps.newLinkedHashMap();
    private Boolean isCritical = false;

    /**
     * Устанавливает флаг критичности для текущего ассерта.
     * Если флаг установлен, все ошибки будут собраны и выброшены при вызове assertAll.
     */
    public void setCritical() {
        isCritical = true;
    }

    /**
     * Выполняет ассертацию, обрабатывая успехи и ошибки.
     * В случае ошибки, она будет залогирована, и ассерта будет добавлен в список ошибок.
     *
     * @param a Ассерт, который необходимо проверить.
     */
    @Override
    protected void doAssert(IAssert<?> a) {
        onBeforeAssert(a);
        try {
            a.doAssert(); // Выполняем ассертацию
            onAssertSuccess(a);
            LOGGER.debug("Успешно проверено: [{}]", a.getActual());
        } catch (AssertionError ex) {
            LOGGER.error(ex.getMessage()); // Логируем сообщение об ошибке
            onAssertFailure(a, ex);
            m_errors.put(ex, a); // Добавляем ошибку в список
            AllureHelper.setStepStatusBroken("SoftAssert:" + ex.getMessage()); // Устанавливаем статус шага в Allure
            if (isCritical) {
                this.assertAll(); // Если критично, выбрасываем все ошибки
            }
        } finally {
            this.isCritical = false; // Сбрасываем флаг критичности после завершения ассерта
            onAfterAssert(a);
        }
    }

    /**
     * Проверяет все собранные ошибки и выбрасывает AssertionError, если есть неудачные ассерты.
     * Сообщение об ошибках формируется и выводится в виде списка.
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
                    sb.append(","); // Добавляем запятую между ошибками
                }
                sb.append("\n\t");
                sb.append(ae.getKey().getMessage()); // Сообщение об ошибке
                ae.getKey().printStackTrace(); // Печатаем стек вызовов для отладки
            }
            if (isCritical) sb.append(" [BLOCKER]"); // Помечаем как блокирующую ошибку, если это критично
            m_errors.clear(); // Очищаем список ошибок
            throw new AssertionError(sb.toString()); // Выбрасываем AssertionError с сообщением
        }
    }

    /**
     * Очищает список собранных ошибок.
     * Используется для сброса состояния ассертов.
     */
    public void flush() {
        m_errors.clear(); // Очищаем список ошибок
    }
}