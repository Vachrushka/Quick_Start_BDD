import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Класс Runner отвечает за запуск тестов Cucumber с использованием TestNG.
 * Он настраивает параметры Cucumber, такие как плагины, пути к фичам и шагам.
 */
@CucumberOptions(
        plugin = {
                "pretty",  // Форматирование вывода в консоли
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"  // Интеграция с Allure для отчетности
        },
        features = "classpath:features",  // Путь к файлам с фичами
        glue = {"ru.lanit.at.steps", "ru.lanit.at.hooks", "ru.lanit.at.corecommonstep"}  // Пакеты с шагами и хуками
)
public class Runner extends AbstractTestNGCucumberTests {

    /**
     * Переопределяет метод scenarios для предоставления данных о сценариях.
     * 
     * @return массив объектов, представляющий сценарии для выполнения.
     */
    @Override
    @DataProvider(parallel = true)  // Указывает, что сценарии могут выполняться параллельно
    public Object[][] scenarios() {
        return super.scenarios();  // Возвращает сценарии из родительского класса
    }
}