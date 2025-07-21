package ru.lanit.at.steps.web;

import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.lanit.at.actions.WebChecks;
import ru.lanit.at.utils.web.pagecontext.PageManager;

import java.util.List;

public class WebCheckWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса WebCheckWebSteps.
     * 
     * @param pageManager Менеджер страниц, используемый для управления контекстом страниц.
     */
    public WebCheckWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    /**
     * Проверяет, что указанный элемент содержит заданный текст.
     *
     * @param elementName Наименование элемента, который необходимо проверить.
     * @param text Список текстов, которые должны содержаться в элементе.
     */
    @Когда("проверить что элемент {string} содержит текст:")
    public void textAppearOnThePage(String elementName, List<String> text) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        WebChecks.elementContainsText(element, text);
        LOGGER.info("элемент '{}' содержит текст '{}'", elementName, text);
    }

    /**
     * Проверяет, что на странице присутствует указанный текст.
     *
     * @param text Текст, который необходимо проверить на странице.
     */
    @Когда("на странице присутствует текст {string}")
    public void textAppearOnThePage(String text) {
        WebChecks.textVisibleOnPage(text, null);
        LOGGER.info("на странице '{}' имеется текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Проверяет, что на странице отсутствует указанный текст.
     *
     * @param text Текст, который необходимо проверить на отсутствие на странице.
     */
    @Когда("на странице отсутствует текст {string}")
    public void textVisibleOnPage(String text) {
        WebChecks.textAbsentOnPage(text, null);
        LOGGER.info("на странице '{}' отсутствует текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Ожидает появления указанного текста на странице в течение заданного времени.
     *
     * @param text           Текст, который необходимо ожидать на странице.
     * @param timeoutSeconds Количество секунд, в течение которых будет происходить ожидание.
     */
    @Когда("подождать появления текста {string} в течение {int} секунд")
    public void waitUntilTextAppearOnPage(String text, int timeoutSeconds) {
        WebChecks.textVisibleOnPage(text, timeoutSeconds);
        LOGGER.info("на странице '{}' имеется текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Ожидает исчезновения указанного текста на странице в течение заданного времени.
     *
     * @param text           Текст, который необходимо ожидать на отсутствие на странице.
     * @param timeoutSeconds Количество секунд, в течение которых будет происходить ожидание.
     */
    @Когда("подождать исчезновения текста {string} в течение {int} секунд")
    public void waitUntilTextAbsentOnPage(String text, int timeoutSeconds) {
        WebChecks.textAbsentOnPage(text, timeoutSeconds);
        LOGGER.info("на странице '{}' отсутствует текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Ожидает появления указанного элемента на странице в течение заданного времени.
     *
     * @param elementName    Наименование элемента, который необходимо ожидать на странице.
     * @param timeoutSeconds Количество секунд, в течение которых будет происходить ожидание.
     */
    @Когда("подождать появления элемента {string} в течение {int} секунд")
    public void waitUntilElementIsVisibleOnPage(String elementName, int timeoutSeconds) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        WebChecks.elementVisibleOnPage(element, timeoutSeconds);
        LOGGER.info("на странице '{}' имеется элемент '{}'", pageManager.getCurrentPage().name(), elementName);
    }

    /**
     * Проверяет, что на странице отображается указанный элемент.
     *
     * @param elementName Наименование элемента, который необходимо проверить.
     */
    @Когда("на странице имеется элемент {string}")
    public void elementAppearOnThePage(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        WebChecks.elementVisibleOnPage(element, null);
        LOGGER.info("на странице '{}' имеется элемент '{}'", pageManager.getCurrentPage().name(), elementName);
    }

    /**
     * Проверяет, что на странице отсутствует указанный элемент.
     *
     * @param elementName Наименование элемента, который необходимо проверить на отсутствие.
     */
    @Когда("на странице отсутствует элемент {string}")
    public void elementAbsentOnPage(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        WebChecks.elementAbsentOnPage(element, null);
        LOGGER.info("на странице '{}' отсутствует элемент '{}'", pageManager.getCurrentPage().name(), elementName);
    }

    /**
     * Проверяет, что текущий URL соответствует указанному значению.
     * <br/>Можно начать написание URL с переменной %{apiUrl}% или %{webUrl}%
     *
     * @param url Часть или полный URL (также может содержать переменные).
     */
    @Тогда("проверить что текущий url соответствует {string}")
    public void currentUrlEqualsExpected(String url) {
        WebChecks.urlEquals(url);
    }

    /**
     * Проверяет, что текущий URL содержит указанный текст.
     * <br/>Можно начать написание URL с переменной %{apiUrl}% или %{webUrl}%
     *
     * @param url Часть URL (также может содержать переменные).
     */
    @Тогда("проверить что текущий url содержит текст {string}")
    public void currentUrlContainsExpected(String url) {
        WebChecks.urlContains(url);
    }
}