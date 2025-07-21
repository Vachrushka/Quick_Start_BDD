package ru.lanit.at.assertion;

import org.aeonbits.owner.ConfigFactory;
import ru.lanit.at.utils.web.properties.Configurations;

/**
 * Менеджер для управления утверждениями (asserts).
 * Этот класс реализует паттерн Singleton с использованием ThreadLocal,
 * что позволяет иметь отдельный экземпляр для каждого потока.
 */
public class AssertsManager {
    private static final ThreadLocal<AssertsManager> assertsManagerThreadLocal = new ThreadLocal<>();
    private static final Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());
    private ExtendedAssert asserts;

    /**
     * Получает экземпляр {@link AssertsManager} для текущего потока.
     * Если экземпляр еще не создан, он будет создан и сохранен в ThreadLocal.
     *
     * @return Экземпляр {@link AssertsManager} для текущего потока.
     */
    public synchronized static AssertsManager getAssertsManager() {
        AssertsManager localInstance = assertsManagerThreadLocal.get();
        if (localInstance == null) {
            synchronized (AssertsManager.class) {
                localInstance = assertsManagerThreadLocal.get();
                if (localInstance == null) {
                    AssertsManager assertsManager = new AssertsManager();
                    assertsManager.setAsserts(new ExtendedAssert());
                    assertsManagerThreadLocal.set(assertsManager);
                    localInstance = assertsManagerThreadLocal.get();
                }
            }
        }
        return localInstance;
    }

    /**
     * Метод для получения {@link ExtendedAssert}, который ранее был помечен как критический.
     * Такой assert приведет к сбою всех тестов, если не пройдет.
     *
     * @return Критический {@link ExtendedAssert}.
     */
    public ExtendedAssert criticalAssert() {
        asserts.setCritical();
        return asserts;
    }

    /**
     * Метод для получения мягкого {@link ExtendedAssert}, который собирает утверждения.
     *
     * @return Мягкий {@link ExtendedAssert}.
     */
    public ExtendedAssert softAssert() {
        return asserts;
    }

    /**
     * Восстанавливает экземпляр {@link ExtendedAssert}.
     * Этот метод очищает все собранные утверждения.
     */
    public void flushAsserts() {
        asserts.flush();
    }

    /**
     * Устанавливает экземпляр {@link ExtendedAssert} для данного менеджера.
     *
     * @param asserts Экземпляр {@link ExtendedAssert}, который будет установлен.
     */
    private void setAsserts(ExtendedAssert asserts) {
        this.asserts = asserts;
    }
}