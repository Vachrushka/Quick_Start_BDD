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
 * Класс, содержащий шаги веб-тестирования для Cucumber.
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
     * Вызывает методы для запуска драйвера и приложения.
     */
    @Если("открыть браузер")
    public void openDriver() {
        DriverManager.startDriver(); // Запуск драйвера
        DriverManager.startApp(); // Запуск приложения
    }

    /**
     * Открывает страницу по указанной ссылке.
     *
     * @param url URL страницы для открытия.
     */
    @Если("открыть url {string}")
    public void open(String url) {
        DriverManager.startDriver(); // Запуск драйвера перед открытием URL
        Selenide.open(url); // Открытие страницы по URL
    }

    /**
     * Открывает новую вкладку в браузере с указанным URL и переключается на нее.
     *
     * @param url URL для новой вкладки.
     */
    @И("открыть новую вкладку с url {string}")
    public void openNewTab(String url) {
        WebActions.openUrlOnNewTab(url); // Открытие новой вкладки с URL
    }

    /**
     * Переключается на следующую вкладку, если вкладок 2.
     * <br/>По факту переключается на последнюю вкладку.
     */
    @И("переключиться на следующую вкладку")
    public void switchNextTab() {
        WebActions.switchToNextTab(null); // Переключение на следующую вкладку
    }

    /**
     * Переключается на вкладку по порядковому номеру.
     *
     * @param number Порядковый номер вкладки в браузере.
     */
    @И("пеерключиться на вкладку по порядковому номеру {int}")
    public void switchNextTabByNumber(int number) {
        WebActions.switchToNextTab(number); // Переключение на вкладку по номеру
    }

    /**
     * Закрывает текущую вкладку и переходит на предыдущую (последняя вкладка в наборе).
     */
    @И("закрыть текущую вкладку и перейти на предыдущую")
    public void closeTabAndSwitchTab() {
        WebActions.closeCurrentTabAndSwitchToPrevious(); // Закрытие текущей вкладки и переход на предыдущую
    }

    /**
     * Закрывает страницу.
     * Закрывает текущий веб-драйвер.
     */
    @Если("закрыть страницу")
    public void closeDriver() {
        WebDriverRunner.getWebDriver().close(); // Закрытие веб-драйвера
    }

    /**
     * Устанавливает текущую страницу по её наименованию.
     * Это действие обозначает, что пользователь находится на определенной странице
     * для работы с описанными элементами в пейдже.
     *
     * @param pageName Наименование страницы, на которую переходит пользователь.
     */
    @Если("пользователь на странице {string}")
    @Когда("инициализация страницы {string}")
    @И("переход на страницу {string}")
    public void setPage(String pageName) {
        WebPage page = getPage(pageName); // Получение страницы по имени
        pageManager.setCurrentPage(page); // Установка текущей страницы в менеджере страниц
    }
}