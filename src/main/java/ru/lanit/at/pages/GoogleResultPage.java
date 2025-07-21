package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$;

/**
 * Класс, представляющий страницу результатов поиска Google.
 * Наследуется от класса WebPage и содержит элементы, 
 * специфичные для страницы результатов поиска.
 */
@Name(value = "Google страница результатов")
public class GoogleResultPage extends WebPage {

    /**
     * Поле для отображения виджета погоды на странице результатов поиска.
     * Элемент выбирается по идентификатору "wob_wc".
     */
    @Name("виджет погоды")
    private SelenideElement searchField = $(By.id("wob_wc"));
}