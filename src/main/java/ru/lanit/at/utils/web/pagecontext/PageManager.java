package ru.lanit.at.utils.web.pagecontext;

/**
 * Класс, который хранит текущую страницу теста.
 * Предоставляет методы для получения и установки текущей страницы.
 */
public class PageManager {

    private WebPage currentPage; // Текущая страница, на которой выполняется тест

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
        return currentPage.initialize(); // Инициализирует и возвращает текущую страницу
    }

    /**
     * Задает текущую страницу по ее имени.
     * 
     * @param webPage экземпляр WebPage, который будет установлен как текущая страница
     */
    public void setCurrentPage(WebPage webPage) {
        this.currentPage = webPage; // Устанавливает текущую страницу
    }

}