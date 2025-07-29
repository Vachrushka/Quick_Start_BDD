package ru.lanit.at.utils.web.pagecontext;

/**
 * Класс, который хранит текущую страницу теста.
 * Этот класс управляет текущей страницей, на которой выполняются тесты.
 */
public class PageManager {

    // Текущая страница, на которой выполняется тестирование
    private WebPage currentPage;

    /**
     * Конструктор класса PageManager.
     * Инициализирует новый экземпляр PageManager без текущей страницы.
     */
    public PageManager() {
    }

    /**
     * Возвращает текущую страницу, на которой в текущий момент производится тестирование.
     * 
     * @return текущая страница типа WebPage
     * @throws IllegalStateException если текущая страница не задана
     */
    public WebPage getCurrentPage() {
        if (currentPage == null) {
            throw new IllegalStateException("Текущая страница не задана");
        }
        // Инициализация текущей страницы перед возвратом
        return currentPage.initialize();
    }

    /**
     * Задает текущую страницу по ее имени.
     * 
     * @param webPage объект типа WebPage, который будет установлен как текущая страница
     */
    public void setCurrentPage(WebPage webPage) {
        this.currentPage = webPage;
    }

}