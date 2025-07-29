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

/**
 * Класс, содержащий действия для работы с веб-страницами, такие как открытие URL, переключение между вкладками и заполнение полей.
 */
public class WebActions {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebActions.class);

    /**
     * Открывает ссылку по переданному url и переводит контекст драйвера на новое окно.
     *
     * @param url - URL, который необходимо открыть в новой вкладке.
     */
    public static void openUrlOnNewTab(String url) {
        String command = String.format("window.open('%s')", url);
        Selenide.executeJavaScript(command); // Выполнение JavaScript для открытия новой вкладки
        List<String> handles = new ArrayList<>(WebDriverRunner.getWebDriver().getWindowHandles()); // Получение всех открытых вкладок
        Selenide.switchTo().window(handles.get(handles.size() - 1)); // Переключение на последнюю открытую вкладку
        LOGGER.info("Отрытие новой вкладки с урл {}", url); // Логирование открытия новой вкладки
    }

    /**
     * Переключается на следующую вкладку или вкладку по порядковому номеру (1, 2, ...).
     *
     * @param tabNumber - номер вкладки для переключения (если null, переключается на последнюю вкладку).
     */
    public static void switchToNextTab(Integer tabNumber) {
        List<String> handles = new ArrayList<>(WebDriverRunner.getWebDriver().getWindowHandles()); // Получение всех открытых вкладок
        if (tabNumber != null) {
            Assert.assertTrue(handles.size() >= tabNumber, String.format(ErrorMessage.BROWSER_TAB_NUMBER_MORE_THAN_TABS, tabNumber)); // Проверка, что номер вкладки не превышает количество открытых вкладок
        }
        tabNumber = tabNumber == null ? handles.size() - 1 : tabNumber - 1; // Если tabNumber null, переключаемся на последнюю вкладку
        Selenide.switchTo().window(handles.get(tabNumber)); // Переключение на указанную вкладку
        LOGGER.info("Переключение на вкладку {}", handles.size()); // Логирование переключения на вкладку
    }

    /**
     * Закрывает текущую вкладку и переключается на предыдущую.
     */
    public static void closeCurrentTabAndSwitchToPrevious() {
        Selenide.closeWindow(); // Закрытие текущей вкладки
        List<String> handles = new ArrayList<>(WebDriverRunner.getWebDriver().getWindowHandles()); // Получение всех открытых вкладок
        Selenide.switchTo().window(handles.get(handles.size() - 1)); // Переключение на последнюю открытую вкладку
    }

    /**
     * Посимвольное заполнение поля.
     *
     * @param element - элемент, который необходимо заполнить.
     * @param text    - значение, которое необходимо ввести в элемент.
     */
    public static void fillInputByCharacter(SelenideElement element, String text) {
        for (char character : text.toCharArray()) { // Проход по каждому символу в строке
            element.sendKeys(String.valueOf(character)); // Ввод символа в элемент
            Sleep.pauseSec(1); // Пауза между вводом символов
        }
    }

    /**
     * Установка чекбокса на элементе.
     *
     * @param element - элемент чекбокса.
     * @param flag    - значение, указывающее, нужно ли установить чекбокс (true) или снять (false).
     */
    public static void setCheckBox(SelenideElement element, boolean flag) {
        element.click(); // Клик по элементу
        if (flag) { // Если необходимо установить чекбокс
            if (!element.isSelected()) { // Проверка, не установлен ли чекбокс
                element.click(); // Установка чекбокса
            }
        } else { // Если необходимо снять чекбокс
            if (element.isSelected()) { // Проверка, установлен ли чекбокс
                element.click(); // Снятие чекбокса
            }
        }
    }
}