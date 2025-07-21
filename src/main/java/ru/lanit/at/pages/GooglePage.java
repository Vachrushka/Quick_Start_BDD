package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$x;

/**
 * Класс, представляющий страницу Google.
 * Наследуется от класса WebPage и содержит элементы управления для взаимодействия с поисковой страницей Google.
 */
@Name(value = "Google")
public class GooglePage extends WebPage {

    /**
     * Поле для ввода поискового запроса.
     * Элемент, представляющий собой текстовое поле для ввода поисковых запросов.
     */
    @Name("поле поиска")
    private SelenideElement searchField = $x("//input[@name='q']");

    /**
     * Кнопка для запуска поиска.
     * Элемент, представляющий собой кнопку, которая инициирует поиск по введенному запросу.
     */
    @Name("кнопка поиска")
    private SelenideElement searchButton = $x("//input[@value='Поиск в Google']");
}