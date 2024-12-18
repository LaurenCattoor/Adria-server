package be.howest.adria.application;

import be.howest.adria.application.serialization.ExplicitExclude;
import be.howest.adria.application.serialization.ExplicitExclusionStrategy;
import com.google.gson.FieldAttributes;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExplicitExclusionStrategyTests {

    static class TestClass {
        @ExplicitExclude
        private String excludedField;

        private final String includedField;

        TestClass(String includedField) {
            this.includedField = includedField;
        }

        String getIncludedField() {
            return includedField;
        }
    }

    @Test
    void testShouldSkipField_withExplicitExcludeAnnotation() throws NoSuchFieldException {
        // Arrange
        ExplicitExclusionStrategy strategy = new ExplicitExclusionStrategy();
        Field excludedField = TestClass.class.getDeclaredField("excludedField");
        FieldAttributes excludedAttributes = new FieldAttributes(excludedField);

        // Act
        boolean shouldSkip = strategy.shouldSkipField(excludedAttributes);

        // Assert
        assertTrue(shouldSkip, "Field with @ExplicitExclude should be skipped.");
    }

    @Test
    void testShouldSkipField_withoutExplicitExcludeAnnotation() throws NoSuchFieldException {
        // Arrange
        ExplicitExclusionStrategy strategy = new ExplicitExclusionStrategy();
        Field includedField = TestClass.class.getDeclaredField("includedField");
        FieldAttributes includedAttributes = new FieldAttributes(includedField);

        // Act
        boolean shouldSkip = strategy.shouldSkipField(includedAttributes);

        // Assert
        assertFalse(shouldSkip, "Field without @ExplicitExclude should not be skipped.");
    }

    @Test
    void testShouldSkipClass_alwaysReturnsFalse() {
        // Arrange
        ExplicitExclusionStrategy strategy = new ExplicitExclusionStrategy();

        // Act & Assert
        assertFalse(strategy.shouldSkipClass(String.class), "shouldSkipClass should always return false.");
        assertFalse(strategy.shouldSkipClass(TestClass.class), "shouldSkipClass should always return false.");
    }
}
