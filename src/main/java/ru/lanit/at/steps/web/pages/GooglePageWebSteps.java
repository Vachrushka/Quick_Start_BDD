package ru.lanit.at.steps.web.pages;

import ru.lanit.at.steps.web.AbstractWebSteps;
import ru.lanit.at.utils.web.pagecontext.PageManager;

/**
 * Класс, представляющий шаги, специфичные для страницы Google.
 * Наследуется от класса AbstractWebSteps.
 * 
 * @author Ваше Имя
 * @version 1.0
 * @since 2023-10-01
 */
public class GooglePageWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса GooglePageWebSteps.
     * 
     * @param pageManager Менеджер страниц, используемый для управления контекстом страниц.
     */
    public GooglePageWebSteps(PageManager pageManager) {
        super(pageManager); // Вызов конструктора родительского класса
    }

    /// реализация шагов специфичных для страницы GooglePage

}