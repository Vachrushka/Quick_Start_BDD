package ru.lanit.at.steps.web;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.ru.Если;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import ru.lanit.at.actions.WebActions;
import ru.lanit.at.utils.selenide.DriverManager;
import ru.lanit.at.utils.web.pagecontext.PageManager;
import ru.lanit.at.utils.web.pagecontext.WebPage;

/**
 * Класс, содержащий шаги для работы с веб-окнами в тестах.
 * Наследуется от AbstractWebSteps и использует PageManager для управления страницами.
 */
public class WindowWebSteps extends AbstractWebSteps {

    /**
     * Конструктор класса WindowWebSteps.
     *
     * @param pageManager Менеджер страниц для управления текущей страницей.
     */
    public WindowWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    /**
     * Открывает браузер.
     * Запускает драйвер и приложение.
     */
    @Если("открыть браузер")
    public void openDriver() {
        DriverManager.startDriver();
        DriverManager.startApp();
    }

    /**
     * Открывает страницу по указанной ссылке.
     *
     * @param url URL страницы, которую нужно открыть.
     */
    @Если("открыть url {string}")
    public void open(String url) {
        DriverManager.startDriver();
        Selenide.open(url);
    }

    /**
     * Открывает новую вкладку в браузере с указанным URL и переключается на нее.
     *
     * @param url URL страницы, которую нужно открыть в новой вкладке.
     */
    @И("открыть новую вкладку с url {string}")
    public void openNewTab(String url) {
        WebActions.openUrlOnNewTab(url);
    }

    /**
     * Переключается на следующую вкладку, если вкладок 2.
     * На самом деле переключается на последнюю открытую вкладку.
     */
    @И("переключиться на следующую вкладку")
    public void switchNextTab() {
        WebActions.switchToNextTab(null);
    }

    /**
     * Переключается на вкладку по порядковому номеру.
     *
     * @param number Порядковый номер вкладки в браузере.
     */
    @И("пеерключиться на вкладку по порядковому номеру {int}")
    public void switchNextTabByNumber(int number) {
        WebActions.switchToNextTab(number);
    }

    /**
     * Закрывает текущую вкладку и переходит на предыдущую (последнюю вкладку в наборе).
     */
    @И("закрыть текущую вкладку и перейти на предыдущую")
    public void closeTabAndSwitchTab() {
        WebActions.closeCurrentTabAndSwitchToPrevious();
    }

    /**
     * Закрывает текущую страницу.
     * Закрывает веб-драйвер.
     */
    @Если("закрыть страницу")
    public void closeDriver() {
        WebDriverRunner.getWebDriver().close();
    }

    /**
     * Устанавливает текущую страницу для работы с описанными элементами на ней.
     *
     * @param pageName Наименование страницы, на которой находится пользователь.
     */
    @Если("пользователь на странице {string}")
    @Когда("инициализация страницы {string}")
    @И("переход на страницу {string}")
    public void setPage(String pageName) {
        WebPage page = getPage(pageName);
        pageManager.setCurrentPage(page);
    }
}