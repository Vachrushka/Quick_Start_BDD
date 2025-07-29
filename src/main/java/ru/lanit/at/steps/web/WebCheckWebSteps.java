package ru.lanit.at.steps.web;

import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.lanit.at.actions.WebChecks;
import ru.lanit.at.utils.web.pagecontext.PageManager;

import java.util.List;

/**
 * Класс, содержащий шаги для проверки веб-элементов с использованием Cucumber.
 * Наследуется от AbstractWebSteps.
 */
public class WebCheckWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса WebCheckWebSteps.
     *
     * @param pageManager менеджер страниц для получения текущей страницы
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
                .getElement(elementName); // Получаем элемент на текущей странице
        WebChecks.elementContainsText(element, text); // Проверяем, содержит ли элемент указанный текст
        LOGGER.info("элемент '{}' содержит текст '{}'", elementName, text); // Логируем результат
    }

    /**
     * Проверка присутствия текста на странице.
     *
     * @param text текст, который должен присутствовать на странице
     */
    @Когда("на странице присутствует текст {string}")
    public void textAppearOnThePage(String text) {
        WebChecks.textVisibleOnPage(text, null); // Проверяем, виден ли текст на странице
        LOGGER.info("на странице '{}' имеется текст '{}'", pageManager.getCurrentPage().name(), text); // Логируем результат
    }

    /**
     * Проверка отсутствия текста на странице.
     *
     * @param text текст, который не должен присутствовать на странице
     */
    @Когда("на странице отсутствует текст {string}")
    public void textVisibleOnPage(String text) {
        WebChecks.textAbsentOnPage(text, null); // Проверяем, отсутствует ли текст на странице
        LOGGER.info("на странице '{}' отсутствует текст '{}'", pageManager.getCurrentPage().name(), text); // Логируем результат
    }

    /**
     * Ожидание появления текста на странице в течение указанного времени.
     *
     * @param text           текст, который должен появиться на странице
     * @param timeoutSeconds количество секунд ожидания
     */
    @Когда("подождать появления текста {string} в течение {int} секунд")
    public void waitUntilTextAppearOnPage(String text, int timeoutSeconds) {
        WebChecks.textVisibleOnPage(text, timeoutSeconds); // Ожидаем, пока текст станет видимым
        LOGGER.info("на странице '{}' имеется текст '{}'", pageManager.getCurrentPage().name(), text); // Логируем результат
    }

    /**
     * Ожидание исчезновения текста на странице в течение указанного времени.
     *
     * @param text           текст, который должен исчезнуть с страницы
     * @param timeoutSeconds количество секунд ожидания
     */
    @Когда("подождать исчезновения текста {string} в течение {int} секунд")
    public void waitUntilTextAbsentOnPage(String text, int timeoutSeconds) {
        WebChecks.textAbsentOnPage(text, timeoutSeconds); // Ожидаем, пока текст исчезнет
        LOGGER.info("на странице '{}' отсутствует текст '{}'", pageManager.getCurrentPage().name(), text); // Логируем результат
    }

    /**
     * Ожидание появления элемента на странице в течение указанного времени.
     *
     * @param elementName    имя элемента, который должен появиться
     * @param timeoutSeconds количество секунд ожидания
     */
    @Когда("подождать появления элемента {string} в течение {int} секунд")
    public void waitUntilElementIsVisibleOnPage(String elementName, int timeoutSeconds) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName); // Получаем элемент на текущей странице
        WebChecks.elementVisibleOnPage(element, timeoutSeconds); // Ожидаем, пока элемент станет видимым
        LOGGER.info("на странице '{}' имеется элемент '{}'", pageManager.getCurrentPage().name(), elementName); // Логируем результат
    }

    /**
     * Проверка, что на странице отображен элемент.
     *
     * @param elementName имя элемента, который должен отображаться
     */
    @Когда("на странице имеется элемент {string}")
    public void elementAppearOnThePage(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName); // Получаем элемент на текущей странице
        WebChecks.elementVisibleOnPage(element, null); // Проверяем, виден ли элемент
        LOGGER.info("на странице '{}' имеется элемент '{}'", pageManager.getCurrentPage().name(), elementName); // Логируем результат
    }

    /**
     * Проверка, что на странице отсутствует элемент.
     *
     * @param elementName имя элемента, который не должен отображаться
     */
    @Когда("на странице отсутствует элемент {string}")
    public void elementAbsentOnPage(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName); // Получаем элемент на текущей странице
        WebChecks.elementAbsentOnPage(element, null); // Проверяем, отсутствует ли элемент
        LOGGER.info("на странице '{}' отсутствует элемент '{}'", pageManager.getCurrentPage().name(), elementName); // Логируем результат
    }

    /**
     * Проверка текущего URL.
     * <br/>Можно начать написание URL с переменной %{apiUrl}% или %{webUrl}%
     *
     * @param url часть или полный URL (также может содержать переменные)
     */
    @Тогда("проверить что текущий url соответствует {string}")
    public void currentUrlEqualsExpected(String url) {
        WebChecks.urlEquals(url); // Проверяем, соответствует ли текущий URL ожидаемому
    }

    /**
     * Проверка текущего URL.
     * <br/>Можно начать написание URL с переменной %{apiUrl}% или %{webUrl}%
     *
     * @param url часть URL (также может содержать переменные)
     */
    @Тогда("проверить что текущий url содержит текст {string}")
    public void currentUrlContainsExpected(String url) {
        WebChecks.urlContains(url); // Проверяем, содержит ли текущий URL указанный текст
    }
}