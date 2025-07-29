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


/**
 * Класс, содержащий шаги для выполнения действий в веб-приложении.
 * Наследуется от AbstractWebSteps.
 */
public class WebActionWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса WebActionWebSteps.
     *
     * @param pageManager менеджер страниц, используемый для получения текущей страницы
     */
    public WebActionWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    /**
     * Нажимает на элемент по тексту.
     *
     * @param text текст элемента, на который нужно кликнуть
     */
    @Когда("кликнуть на элемент по тексту {string}")
    public void clickElementWithText(String text) {
        $(Selectors.byText(text))
                .shouldBe(Condition.visible)
                .click(); // Кликаем на элемент, если он видим
        LOGGER.info("клик на элемент по тексту '{}'", text);
    }

    /**
     * Кликает на элемент по его имени.
     *
     * @param elementName имя элемента, на который нужно кликнуть
     */
    @Если("кликнуть на элемент {string}")
    public void clickOnElement(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.visible, Duration.ofSeconds(10)) // Ждем, пока элемент станет видимым
                .click(); // Кликаем на элемент
        LOGGER.info("клик на элемент '{}'", elementName);
    }

    /**
     * Устанавливает чекбокс на элементе.
     *
     * @param elementName имя элемента, на котором нужно установить чекбокс
     */
    @Если("установить чекбокс на элементе {string}")
    public void selectCheckboxOnElement(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.enabled, Duration.ofSeconds(60)); // Ждем, пока элемент станет доступным
        WebActions.setCheckBox(element, true); // Устанавливаем чекбокс
        LOGGER.info("чекбокс  установлен на элементе '{}'", elementName);
    }

    /**
     * Убирает чекбокс на элементе.
     *
     * @param elementName имя элемента, на котором нужно убрать чекбокс
     */
    @Если("убрать чекбокс на элементе {string}")
    public void unselectCheckboxOnElement(String elementName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.enabled, Duration.ofSeconds(60)); // Ждем, пока элемент станет доступным
        WebActions.setCheckBox(element, false); // Убираем чекбокс
        LOGGER.info("чекбокс снят на элементе '{}'", elementName);
    }

    /**
     * Скроллит страницу до элемента.
     *
     * @param elementName наименование элемента, до которого нужно проскроллить
     */
    @Когда("проскроллить страницу до элемента {string}")
    public void scrollToElement(String elementName) {
        SelenideElement element = pageManager.getCurrentPage().getElement(elementName);
        element.shouldBe(Condition.visible)
                .scrollIntoView("{block: 'center'}"); // Скроллим до элемента
        LOGGER.info("скролл страницы до элемента '{}'", elementName);
    }

    /**
     * Скроллит страницу до текста.
     *
     * @param text текст, до которого нужно проскроллить
     */
    @Когда("проскроллить страницу до текста {string}")
    public void scrollToText(String text) {
        SelenideElement element = $(Selectors.byText(text));
        element.shouldBe(Condition.visible)
                .scrollIntoView("{block: 'center'}"); // Скроллим до текста
        LOGGER.info("скролл страницы до текста '{}'", text);
    }

    /**
     * Ждет указанное количество секунд.
     *
     * @param timeout количество секунд для ожидания
     */
    @И("подождать {int} сек")
    public void waitSeconds(int timeout) {
        Sleep.pauseSec(timeout); // Пауза на указанное количество секунд
    }

    /**
     * Вводит значение в элемент.
     *
     * @param field имя элемента, в который нужно ввести значение
     * @param value значение, которое нужно ввести
     */
    @Когда("ввести в поле {string} значение {string}")
    public void fillTheField(String field, String value) {
        value = replaceVars(value, getStorage()); // Заменяем переменные в значении
        SelenideElement fieldElement = pageManager
                .getCurrentPage()
                .getElement(field);
        fieldElement
                .shouldBe(Condition.visible, Duration.ofSeconds(60)) // Ждем, пока элемент станет видимым
                .setValue(value); // Вводим значение в элемент
        LOGGER.info("в поле '{}' введено значение '{}'", field, value);
    }

    /**
     * Сохраняет значение из поля под указанным именем.
     *
     * @param field имя элемента, из которого нужно сохранить значение
     * @param key имя, под которым нужно сохранить значение
     */
    @Когда("сохранить значение из поля {string} под именем {string}")
    public void saveTextField(String field, String key) {
        SelenideElement fieldElement = pageManager
                .getCurrentPage()
                .getElement(field);
        String elementValue = fieldElement
                .shouldBe(Condition.visible, Duration.ofSeconds(60)) // Ждем, пока элемент станет видимым
                .getValue(); // Получаем значение из элемента
        saveValueInStorage(key, elementValue); // Сохраняем значение в хранилище
        LOGGER.info("значение '{}' сохранено под именем '{}'", elementValue, key);
    }

    /**
     * Очищает поле.
     *
     * @param elementName наименование элемента, которое нужно очистить
     */
    @Если("очистить поле {string}")
    public void clearFiled(String elementName) {
        pageManager
                .getCurrentPage()
                .getElement(elementName)
                .shouldBe(Condition.visible) // Ждем, пока элемент станет видимым
                .clear(); // Очищаем поле
    }
}