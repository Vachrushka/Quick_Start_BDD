package ru.lanit.at.steps.web;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selectors;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.ru.Если;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import ru.lanit.at.actions.WebActions;
import ru.lanit.at.utils.Sleep;
import ru.lanit.at.utils.web.pagecontext.PageManager;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static ru.lanit.at.utils.VariableUtil.replaceVars;

public class WebActionWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса WebActionWebSteps.
     *
     * @param pageManager менеджер страниц, используемый для взаимодействия с элементами на странице.
     */
    public WebActionWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    /**
     * Нажимает на элемент по заданному тексту.
     *
     * @param text текст элемента, на который нужно кликнуть.
     */
    @Когда("кликнуть на элемент по тексту {string}")
    public void clickElementWithText(String text) {
        $(Selectors.byText(text))
                .shouldBe(Condition.visible)
                .click();
        LOGGER.info("клик на элемент по тексту '{}'", text);
    }

    /**
     * Кликает на элемент по его имени.
     *
     * @param elementName имя элемента, на который нужно кликнуть.
     */
    @Если("кликнуть на элемент {string}")
    public void clickOnElement(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.visible, Duration.ofSeconds(10))
                .click();
        LOGGER.info("клик на элемент '{}'", elementName);
    }

    /**
     * Устанавливает чекбокс на указанном элементе.
     *
     * @param elementName имя элемента, на котором нужно установить чекбокс.
     */
    @Если("установить чекбокс на элементе {string}")
    public void selectCheckboxOnElement(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.enabled, Duration.ofSeconds(60));
        WebActions.setCheckBox(element, true);
        LOGGER.info("чекбокс установлен на элементе '{}'", elementName);
    }

    /**
     * Убирает чекбокс на указанном элементе.
     *
     * @param elementName имя элемента, на котором нужно убрать чекбокс.
     */
    @Если("убрать чекбокс на элементе {string}")
    public void unselectCheckboxOnElement(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.enabled, Duration.ofSeconds(60));
        WebActions.setCheckBox(element, false);
        LOGGER.info("чекбокс снят на элементе '{}'", elementName);
    }

    /**
     * Прокручивает страницу до указанного элемента.
     *
     * @param elementName имя элемента, до которого нужно прокрутить страницу.
     */
    @Когда("проскроллить страницу до элемента {string}")
    public void scrollToElement(String elementName) {
        SelenideElement element = pageManager.getCurrentPage().getElement(elementName);
        element.shouldBe(Condition.visible)
                .scrollIntoView("{block: 'center'}");
        LOGGER.info("скролл страницы до элемента '{}'", elementName);
    }

    /**
     * Прокручивает страницу до указанного текста.
     *
     * @param text текст, до которого нужно прокрутить страницу.
     */
    @Когда("проскроллить страницу до текста {string}")
    public void scrollToText(String text) {
        SelenideElement element = $(Selectors.byText(text));
        element.shouldBe(Condition.visible)
                .scrollIntoView("{block: 'center'}");
        LOGGER.info("скролл страницы до текста '{}'", text);
    }

    /**
     * Ожидает указанное количество секунд.
     *
     * @param timeout количество секунд, на которое нужно приостановить выполнение.
     */
    @И("подождать {int} сек")
    public void waitSeconds(int timeout) {
        Sleep.pauseSec(timeout);
    }

    /**
     * Вводит значение в указанное поле.
     *
     * @param field имя элемента, в которое нужно ввести значение.
     * @param value значение, которое нужно ввести в поле.
     */
    @Когда("ввести в поле {string} значение {string}")
    public void fillTheField(String field, String value) {
        value = replaceVars(value, getStorage());
        SelenideElement fieldElement = pageManager
                .getCurrentPage()
                .getElement(field);
        fieldElement
                .shouldBe(Condition.visible, Duration.ofSeconds(60))
                .setValue(value);
        LOGGER.info("в поле '{}' введено значение '{}'", field, value);
    }

    /**
     * Сохраняет значение из указанного поля под заданным именем.
     *
     * @param field имя элемента, из которого нужно сохранить значение.
     * @param key   имя, под которым нужно сохранить значение.
     */
    @Когда("сохранить значение из поля {string} под именем {string}")
    public void saveTextField(String field, String key) {
        SelenideElement fieldElement = pageManager
                .getCurrentPage()
                .getElement(field);
        String elementValue = fieldElement
                .shouldBe(Condition.visible, Duration.ofSeconds(60))
                .getValue();
        saveValueInStorage(key, elementValue);
        LOGGER.info("значение '{}' сохранено под именем '{}'", elementValue, key);
    }

    /**
     * Очищает указанное поле.
     *
     * @param elementName имя элемента, которое нужно очистить.
     */
    @Если("очистить поле {string}")
    public void clearFiled(String elementName) {
        pageManager
                .getCurrentPage()
                .getElement(elementName)
                .shouldBe(Condition.visible)
                .clear();
    }
}