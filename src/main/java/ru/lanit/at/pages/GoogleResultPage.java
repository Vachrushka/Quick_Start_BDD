package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$;

/**
 * Класс, представляющий страницу результатов поиска Google.
 * Наследуется от класса WebPage.
 * 
 * @author Ваше имя
 * @version 1.0
 * @since 2023-10-01
 */
@Name(value = "Google страница результатов")
public class GoogleResultPage extends WebPage {

    /**
     * Элемент, представляющий виджет погоды на странице.
     * Используется для взаимодействия с виджетом погоды.
     */
    @Name("виджет погоды")
    private SelenideElement searchField = $(By.id("wob_wc")); // Инициализация элемента с помощью Selenide
}