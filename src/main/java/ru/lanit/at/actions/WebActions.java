package ru.lanit.at.actions;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import ru.lanit.at.utils.ErrorMessage;
import ru.lanit.at.utils.Sleep;

import java.util.ArrayList;
import java.util.List;

public class WebActions {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebActions.class);

    /**
     * Открывает ссылку по переданному url и переводит контекст драйвера на новое окно.
     *
     * @param url - URL, который необходимо открыть в новой вкладке.
     */
    public static void openUrlOnNewTab(String url) {
        String command = String.format("window.open('%s')", url);
        Selenide.executeJavaScript(command);
        List<String> handles = new ArrayList<>(WebDriverRunner.getWebDriver().getWindowHandles());
        Selenide.switchTo().window(handles.get(handles.size() - 1));
        LOGGER.info("Отрытие новой вкладки с урл {}", url);
    }

    /**
     * Переключается на следующую вкладку или вкладку по порядковому номеру (1, 2, ...).
     *
     * @param tabNumber - номер вкладки, на которую нужно переключиться.
     *                   Если null, переключается на последнюю вкладку.
     */
    public static void switchToNextTab(Integer tabNumber) {
        List<String> handles = new ArrayList<>(WebDriverRunner.getWebDriver().getWindowHandles());
        if (tabNumber != null) {
            Assert.assertTrue(handles.size() >= tabNumber, String.format(ErrorMessage.BROWSER_TAB_NUMBER_MORE_THAN_TABS, tabNumber));
        }
        tabNumber = tabNumber == null ? handles.size() - 1 : tabNumber - 1;
        Selenide.switchTo().window(handles.get(tabNumber));
        LOGGER.info("Переключение на вкладку {}", handles.size());
    }

    /**
     * Закрывает текущую вкладку и переключается на предыдущую.
     * Если это последняя вкладка, то ничего не происходит.
     */
    public static void closeCurrentTabAndSwitchToPrevious() {
        Selenide.closeWindow();
        List<String> handles = new ArrayList<>(WebDriverRunner.getWebDriver().getWindowHandles());
        // Переключаемся на последнюю оставшуюся вкладку после закрытия текущей
        Selenide.switchTo().window(handles.get(handles.size() - 1));
    }

    /**
     * Посимвольное заполнение поля.
     *
     * @param element - элемент, который нужно заполнить.
     * @param text    - текст, который необходимо ввести в элемент.
     */
    public static void fillInputByCharacter(SelenideElement element, String text) {
        for (char character : text.toCharArray()) {
            element.sendKeys(String.valueOf(character));
            Sleep.pauseSec(1); // Пауза в 1 секунду между вводом символов
        }
    }

    /**
     * Установка чекбокса на элементе.
     *
     * @param element - элемент, который представляет чекбокс.
     * @param flag    - значение, указывающее, нужно ли устанавливать (true) или снимать (false) чекбокс.
     */
    public static void setCheckBox(SelenideElement element, boolean flag) {
        element.click(); // Кликаем по элементу, чтобы изменить его состояние
        if (flag) {
            // Если нужно установить чекбокс, проверяем, не установлен ли он уже
            if (!element.isSelected()) {
                element.click();
            }
        } else {
            // Если нужно снять установку чекбокса, проверяем, установлен ли он
            if (element.isSelected()) {
                element.click();
            }
        }
    }
}