package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$x;

/**
 * Класс, представляющий страницу Google.
 * Наследует функциональность от класса WebPage.
 */
@Name(value = "Google")
public class GooglePage extends WebPage {

    /**
     * Поле для ввода текста поиска на странице Google.
     * Используется для взаимодействия с элементом поиска.
     */
    @Name("поле поиска")
    private SelenideElement searchField = $x("//input[@name='q']");

    /**
     * Кнопка для выполнения поиска на странице Google.
     * Используется для взаимодействия с кнопкой поиска.
     */
    @Name("кнопка поиска")
    private SelenideElement searchButton = $x("//input[@value='Поиск в Google']");
}