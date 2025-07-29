package ru.lanit.at.assertion;

import org.aeonbits.owner.ConfigFactory;
import ru.lanit.at.utils.web.properties.Configurations;

/**
 * Class that manages assertions in a thread-safe manner.
 * This class provides methods to retrieve critical and soft assertions.
 */
public class AssertsManager {
    // Thread-local instance of AssertsManager to ensure thread safety.
    private static final ThreadLocal<AssertsManager> assertsManagerThreadLocal = new ThreadLocal<>();
    
    // Configuration instance created using the ConfigFactory.
    private static final Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());
    
    // Instance of ExtendedAssert used for assertions.
    private ExtendedAssert asserts;

    /**
     * Retrieves the singleton instance of AssertsManager for the current thread.
     * If the instance does not exist, it creates a new one.
     *
     * @return The singleton instance of AssertsManager for the current thread.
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
     * Method to get {@link ExtendedAssert} previously marked as critical.
     * Such assert will fail all tests.
     *
     * @return Critical {@link ExtendedAssert}.
     */
    public ExtendedAssert criticalAssert() {
        asserts.setCritical(); // Mark the assert as critical.
        return asserts;
    }

    /**
     * Method to get soft {@link ExtendedAssert} that collects assertions.
     *
     * @return Soft {@link ExtendedAssert}.
     */
    public ExtendedAssert softAssert() {
        return asserts; // Return the soft assert instance.
    }

    /**
     * Recreates instance of {@link ExtendedAssert}.
     * This method flushes the current assertions.
     */
    public void flushAsserts() {
        asserts.flush(); // Flush the current assertions.
    }

    /**
     * Sets the {@link ExtendedAssert} instance for this AssertsManager.
     *
     * @param asserts The {@link ExtendedAssert} instance to set.
     */
    private void setAsserts(ExtendedAssert asserts) {
        this.asserts = asserts; // Assign the provided ExtendedAssert instance.
    }
}