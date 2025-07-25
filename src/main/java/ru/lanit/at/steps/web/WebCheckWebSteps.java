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
     * @param pageManager менеджер страниц, используемый для получения текущей страницы
     */
    public WebCheckWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    /**
     * Проверка присутствия текста на указанном элементе на странице.
     *
     * @param elementName имя элемента, на котором проверяется текст
     * @param text список текстов, которые должны содержаться в элементе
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
     * Проверка присутствия текста на странице.
     *
     * @param text текст, который должен присутствовать на странице
     */
    @Когда("на странице присутствует текст {string}")
    public void textAppearOnThePage(String text) {
        WebChecks.textVisibleOnPage(text, null);
        LOGGER.info("на странице '{}' имеется текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Проверка отсутствия текста на странице.
     *
     * @param text текст, который не должен присутствовать на странице
     */
    @Когда("на странице отсутствует текст {string}")
    public void textVisibleOnPage(String text) {
        WebChecks.textAbsentOnPage(text, null);
        LOGGER.info("на странице '{}' отсутствует текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Ожидание появления текста на странице в течение указанного времени.
     *
     * @param text           текст, который должен появиться на странице
     * @param timeoutSeconds количество секунд ожидания
     */
    @Когда("подождать появления текста {string} в течение {int} секунд")
    public void waitUntilTextAppearOnPage(String text, int timeoutSeconds) {
        WebChecks.textVisibleOnPage(text, timeoutSeconds);
        LOGGER.info("на странице '{}' имеется текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Ожидание исчезновения текста на странице в течение указанного времени.
     *
     * @param text           текст, который должен исчезнуть с страницы
     * @param timeoutSeconds количество секунд ожидания
     */
    @Когда("подождать исчезновения текста {string} в течение {int} секунд")
    public void waitUntilTextAbsentOnPage(String text, int timeoutSeconds) {
        WebChecks.textAbsentOnPage(text, timeoutSeconds);
        LOGGER.info("на странице '{}' отсутствует текст '{}'", pageManager.getCurrentPage().name(), text);
    }

    /**
     * Ожидание появления элемента на странице в течение указанного времени.
     *
     * @param elementName    имя элемента, который должен появиться на странице
     * @param timeoutSeconds количество секунд ожидания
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
     * Проверка, что на странице отображен указанный элемент.
     *
     * @param elementName имя элемента, который должен быть виден на странице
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
     * Проверка, что на странице отсутствует указанный элемент.
     *
     * @param elementName имя элемента, который не должен быть виден на странице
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
     * Проверка текущего URL страницы.
     * <br/>Можно начать написание URL с переменной %{apiUrl}% или %{webUrl}%
     *
     * @param url часть или полный URL (также может содержать переменные)
     */
    @Тогда("проверить что текущий url соответствует {string}")
    public void currentUrlEqualsExpected(String url) {
        WebChecks.urlEquals(url);
    }

    /**
     * Проверка, что текущий URL содержит указанный текст.
     * <br/>Можно начать написание URL с переменной %{apiUrl}% или %{webUrl}%
     *
     * @param url часть URL (также может содержать переменные)
     */
    @Тогда("проверить что текущий url содержит текст {string}")
    public void currentUrlContainsExpected(String url) {
        WebChecks.urlContains(url);
    }
}