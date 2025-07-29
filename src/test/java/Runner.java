import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


/**
 * Класс Runner предназначен для запуска тестов Cucumber с использованием TestNG.
 * Он наследует функциональность от AbstractTestNGCucumberTests и настраивает параметры Cucumber.
 */
@CucumberOptions(
        plugin = {
                "pretty", // Использует плагин для красивого вывода результатов в консоль
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Интеграция с Allure для отчетности
        },
        features = "classpath:features", // Путь к файлам с фичами
        glue = {"ru.lanit.at.steps", "ru.lanit.at.hooks", "ru.lanit.at.corecommonstep"} // Пакеты с шагами и хуками
)
public class Runner extends AbstractTestNGCucumberTests {

    /**
     * Метод scenarios предоставляет данные для тестов в виде двумерного массива объектов.
     * 
     * @return двумерный массив объектов, представляющий сценарии для выполнения
     */
    @Override
    @DataProvider(parallel = true) // Указывает, что тесты могут выполняться параллельно
    public Object[][] scenarios() {
        return super.scenarios(); // Возвращает сценарии из родительского класса
    }
}