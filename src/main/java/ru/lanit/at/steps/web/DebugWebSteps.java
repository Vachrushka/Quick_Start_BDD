package ru.lanit.at.steps.web;

import io.cucumber.java.ru.Если;
import ru.lanit.at.utils.web.pagecontext.PageManager;

/**
 * Класс DebugWebSteps отвечает за реализацию шагов веб-тестирования.
 * Наследуется от AbstractWebSteps для использования общих функциональных возможностей.
 */
public class DebugWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса DebugWebSteps.
     *
     * @param pageManager Менеджер страниц, используемый для управления контекстом страниц.
     */
    public DebugWebSteps(PageManager pageManager) {
        super(pageManager); // Вызов конструктора родительского класса
    }

    /**
     * Метод, который выполняет шаг с указанным номером.
     *
     * @param stepNum Номер шага, который будет выполнен.
     */
    @Если("шаг № {string}")
    public void stepNumber(String stepNum) {
        LOGGER.info("Шаг номер " + stepNum); // Логирование номера шага
    }
}