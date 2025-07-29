package ru.lanit.at.assertion;

/**
 * Enum representing different types of assertion errors.
 * This enum can be used to categorize assertion errors 
 * into soft and critical types.
 */
public enum AssertErrorType {

    /** Represents a soft assertion error. */
    SOFT_ASSERT("SoftAssert"),

    /** Represents a critical assertion error. */
    CRITICAL_ASSERT("CriticalAssert");

    /** The name associated with the assertion error type. */
    private String name;

    /**
     * Constructor for AssertErrorType.
     *
     * @param name The name of the assertion error type.
     */
    AssertErrorType(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the assertion error type.
     *
     * @return The name of the assertion error type.
     */
    public String getName() {
        return name;
    }
}