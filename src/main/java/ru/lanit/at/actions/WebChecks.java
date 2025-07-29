package ru.lanit.at.actions;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selectors;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.ex.ElementNotFound;
import com.codeborne.selenide.ex.ElementShould;
import org.aeonbits.owner.ConfigFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import ru.lanit.at.utils.ErrorMessage;
import ru.lanit.at.utils.selenide.command.Commands;
import ru.lanit.at.utils.web.properties.WebConfigurations;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Selenide.$;
import static java.lang.String.format;

/**
 * Класс, содержащий методы для проверки состояния веб-элементов на странице.
 */
public class WebChecks {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebChecks.class);

    /**
     * Получает таймаут в секундах.
     *
     * @param timeout таймаут в секундах, может быть null
     * @return таймаут в секундах
     */
    private static Integer getTimeoutSeconds(Integer timeout) {
        WebConfigurations cfg = ConfigFactory.create(WebConfigurations.class);
        return timeout == null ? cfg.webDriverTimeoutSeconds() : timeout;
    }

    /**
     * Проверяет что текущий url равен переданному.
     *
     * @param url ожидаемый url
     */
    public static void urlEquals(String url) {
        Assert.assertEquals(WebDriverRunner.getWebDriver().getCurrentUrl(), url,
                format(ErrorMessage.URL_NOT_EQUAL_ACTUAL, url, WebDriverRunner.getWebDriver().getCurrentUrl()));
        LOGGER.info("url '{}' равен текущему '{}'", url, WebDriverRunner.getWebDriver().getCurrentUrl());
    }

    /**
     * Проверяет что текущий url содержит текст.
     *
     * @param text ожидаемый текст
     */
    public static void urlContains(String text) {
        Assert.assertTrue(WebDriverRunner.getWebDriver().getCurrentUrl().contains(text),
                format(ErrorMessage.URL_NOT_CONTAINS_TEXT, WebDriverRunner.getWebDriver().getCurrentUrl(), text));
        LOGGER.info("Текущий url '{}' содержит текст '{}'", WebDriverRunner.getWebDriver().getCurrentUrl(), text);
    }

    /**
     * Проверяет, что атрибут элемента равен ожидаемому.
     *
     * @param element     Элемент
     * @param attrName    Атрибут
     * @param expectValue Ожидаемое значение атрибута
     * @param timeoutSeconds количество секунд, в течение которых ожидается атрибут
     */
    public static void checkAttribute(SelenideElement element, String attrName, String expectValue, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element
                .shouldBe(Condition.exist, Duration.ofSeconds(timeout)) // Ожидаем, что элемент существует
                .shouldBe(Condition.attribute(attrName, expectValue), Duration.ofSeconds(timeout)); // Проверяем атрибут
    }

    /**
     * Проверяет, что на странице доступен элемент.
     *
     * @param element Элемент для проверки
     * @param timeoutSeconds количество секунд, в течение которых ожидается доступность элемента
     */
    public static void elementEnablesOnPage(SelenideElement element, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element.shouldBe(Condition.enabled, Duration.ofSeconds(timeout)); // Ожидаем, что элемент доступен
    }

    /**
     * Проверяет, что на странице имеется элемент.
     *
     * @param element Элемент для проверки
     * @param timeoutSeconds количество секунд, в течение которых ожидается видимость элемента
     */
    public static void elementVisibleOnPage(SelenideElement element, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element.shouldBe(Condition.visible, Duration.ofSeconds(timeout)); // Ожидаем, что элемент видим
    }

    /**
     * Проверяет, что элемент имеет текст.
     *
     * @param element Элемент для проверки
     * @param text Ожидаемый текст
     */
    public static void elementContainsText(SelenideElement element, String text) {
        element.execute(Commands.checkSoft(Condition.text(text), null)); // Проверяем, что элемент содержит текст
    }

    /**
     * Проверяет, что элемент содержит текст из списка.
     *
     * @param element Элемент для проверки
     * @param texts Список ожидаемых текстов
     */
    public static void elementContainsText(SelenideElement element, List<String> texts) {
        for (String s : texts) {
            element.execute(Commands.checkSoft(Condition.text(s), Duration.ofSeconds(10))); // Проверяем каждый текст из списка
        }
    }

    /**
     * Проверяет, что на странице имеется текст.
     *
     * @param text Ожидаемый текст
     * @param timeoutSeconds количество секунд, в течение которых ожидается видимость текста
     */
    public static void textVisibleOnPage(String text, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        $(Selectors.byText(text))
                .shouldBe(Condition.visible, Duration.ofSeconds(timeout)); // Ожидаем, что текст видим
    }

    /**
     * Проверяет, что на странице отсутствует текст.
     *
     * @param text Ожидаемый текст
     * @param timeoutSeconds количество секунд, в течение которых ожидается отсутствие текста
     */
    public static void textAbsentOnPage(String text, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        $(Selectors.byText(text))
                .shouldBe(Condition.not(Condition.visible), Duration.ofSeconds(timeout)); // Ожидаем, что текст отсутствует
    }

    /**
     * Проверяет, что на странице отсутствует элемент.
     *
     * @param element Элемент для проверки
     * @param timeoutSeconds количество секунд, в течение которых ожидается отсутствие элемента
     */
    public static void elementAbsentOnPage(SelenideElement element, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element
                .shouldBe(Condition.not(Condition.visible), Duration.ofSeconds(timeout)); // Ожидаем, что элемент отсутствует
    }

    /**
     * Проверяет, что текст элемента соответствует ожидаемому тексту.
     *
     * @param element        элемент
     * @param expectedText   ожидаемый текст
     * @param timeoutSeconds количество секунд, в течение которых ожидается текст
     */
    public static void elementTextEqualsExpectedText(SelenideElement element, String expectedText, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element.shouldBe(Condition.exactTextCaseSensitive(expectedText), Duration.ofSeconds(timeout)); // Ожидаем, что текст совпадает
    }

    /**
     * Проверяет, что текст элемента не соответствует ожидаемому тексту.
     *
     * @param element        элемент
     * @param expectedText   текст
     * @param timeoutSeconds количество секунд, в течение которых ожидается текст
     */
    public static void elementTextNotEqualsExpectedText(SelenideElement element, String expectedText, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element.shouldNotBe(Condition.exactTextCaseSensitive(expectedText), Duration.ofSeconds(timeout)); // Ожидаем, что текст не совпадает
    }

    /**
     * Проверяет, что текст элемента содержит ожидаемый текст.
     *
     * @param element        элемент
     * @param expectedText   ожидаемый текст или регулярное выражение
     * @param timeoutSeconds количество секунд, в течение которых ожидается текст
     */
    public static void elementTextContainsExpectedText(SelenideElement element, String expectedText, Integer timeoutSeconds) {
        int timeout = getTimeoutSeconds(timeoutSeconds);
        element.shouldBe(Condition.matchText(expectedText), Duration.ofSeconds(timeout)); // Ожидаем, что текст содержит ожидаемый
    }

    /**
     * Проверяет, появился ли элемент за переданное время.
     *
     * @param element        веб-элемент
     * @param timeoutSeconds таймаут ожидания (может быть null, в таком случае будет использоваться параметр из конфига webdriver.timeoutSeconds)
     * @return true, если элемент появился, иначе false
     */
    public static boolean isElementWillAppear(SelenideElement element, Integer timeoutSeconds) {
        try {
            elementVisibleOnPage(element, timeoutSeconds); // Проверяем видимость элемента
            return true; // Элемент появился
        } catch (ElementNotFound elementNotFound) {
            return false; // Элемент не найден
        }
    }

    /**
     * Проверяет, исчез ли элемент за переданное время.
     *
     * @param element        веб-элемент
     * @param timeoutSeconds таймаут ожидания (может быть null, в таком случае будет использоваться параметр из конфига webdriver.timeoutSeconds)
     * @return true, если элемент исчез, иначе false
     */
    public static boolean isElementWillDisappear(SelenideElement element, Integer timeoutSeconds) {
        try {
            elementAbsentOnPage(element, timeoutSeconds); // Проверяем отсутствие элемента
            return true; // Элемент исчез
        } catch (ElementShould elementShould) {
            return false; // Элемент все еще присутствует
        }
    }

    /**
     * Проверяет, исчез ли элемент за переданное время.
     *
     * @param xpath          xpath веб-элемента
     * @param timeoutSeconds таймаут ожидания (может быть null, в таком случае будет использоваться параметр из конфига webdriver.timeoutSeconds)
     * @return true, если элемент исчез, иначе false
     */
    public static boolean isElementWillDisappear(String xpath, Integer timeoutSeconds) {
        try {
            SelenideElement element = $(Selectors.byXpath(xpath)); // Находим элемент по xpath
            elementAbsentOnPage(element, timeoutSeconds); // Проверяем отсутствие элемента
            return true; // Элемент исчез
        } catch (ElementShould elementShould) {
            return false; // Элемент все еще присутствует
        }
    }
}