package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$x;

/**
 * Класс, представляющий страницу Google.
 * Наследуется от класса WebPage и содержит элементы управления для взаимодействия с поисковой страницей Google.
 *
 * @since 1.0
 * @author Ваше Имя
 */
@Name(value = "Google")
public class GooglePage extends WebPage {

    /**
     * Поле для ввода поискового запроса.
     * Селектор: "//input[@name='q']"
     */
    @Name("поле поиска")
    private SelenideElement searchField = $x("//input[@name='q']");

    /**
     * Кнопка для запуска поиска.
     * Селектор: "//input[@value='Поиск в Google']"
     */
    @Name("кнопка поиска")
    private SelenideElement searchButton = $x("//input[@value='Поиск в Google']");
}