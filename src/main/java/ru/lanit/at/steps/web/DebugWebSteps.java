package ru.lanit.at.steps.web;

import io.cucumber.java.ru.Если;
import ru.lanit.at.utils.web.pagecontext.PageManager;

/**
 * Класс, представляющий шаги веб-тестирования для отладки.
 * Наследуется от AbstractWebSteps и содержит шаги, используемые в тестах.
 */
public class DebugWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса DebugWebSteps.
     *
     * @param pageManager Менеджер страниц, используемый для управления контекстом страниц.
     */
    public DebugWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    /**
     * Метод, представляющий шаг с номером.
     * Логирует номер шага, который будет выполнен.
     *
     * @param stepNum Номер шага, переданный в виде строки.
     */
    @Если("шаг № {string}")
    public void stepNumber(String stepNum) {
        LOGGER.info("Шаг номер " + stepNum); // Логируем номер шага для отладки
    }
}