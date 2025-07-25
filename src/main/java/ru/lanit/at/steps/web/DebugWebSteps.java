package ru.lanit.at.steps.web;

import io.cucumber.java.ru.Если;
import ru.lanit.at.utils.web.pagecontext.PageManager;

/**
 * Класс, содержащий шаги для отладки веб-тестов.
 * Наследуется от AbstractWebSteps и предоставляет реализацию шагов,
 * используемых в тестах, написанных с использованием Cucumber.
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
     * Логирует информацию о текущем шаге с его номером.
     * 
     * @param stepNum Номер шага, переданный в виде строки.
     */
    @Если("шаг № {string}")
    public void stepNumber(String stepNum) {
        LOGGER.info("Шаг номер " + stepNum);
    }
}