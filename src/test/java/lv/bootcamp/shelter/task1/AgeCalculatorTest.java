package lv.bootcamp.shelter.task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 1: Pure logic tests
 * <p>
 * Practice:
 * - Arrange-Act-Assert pattern
 * - Good test naming
 * - assertEquals for return values
 * - assertThrows for invalid input
 * <p>
 * Instructions:
 * Write tests for AgeCalculator. Each TODO describes one test to write.
 * Remove the TODO comments as you implement each test.
 */
@DisplayName("AgeCalculator")
class AgeCalculatorTest {

    private AgeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new AgeCalculator();
    }

    // --- toMonths() ---

    @Test
    @DisplayName("toMonths: 0 years returns 0 months")
    void shouldReturnZeroMonthsForZeroYears() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        // Act
        int result = calculator.toMonths(0);
        //Assert
        assertEquals(0, result);
    }

    @Test
    @DisplayName("toMonths: positive years returns correct months")
    void shouldConvertPositiveYearsToMonths() {
        // TODO: Test that 3 years = 36 months
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        int result = calculator.toMonths(3);
        //Assert
        assertEquals(36, result);
    }

    @Test
    @DisplayName("toMonths: negative years throws IllegalArgumentException")
    void shouldThrowForNegativeYears() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act & Assert
        IllegalArgumentException exception  = assertThrows(IllegalArgumentException.class,
                () -> calculator.toMonths(-1));
        assertTrue(exception.getMessage().contains("negative"));

    }

    // --- dogToHumanYears() ---

    @Test
    @DisplayName("dogToHumanYears: age 0 returns 0")
    void shouldReturnZeroHumanYearsForPuppy() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        int result = calculator.dogToHumanYears(0);
        //Assert
        assertEquals(0, result);
    }

    @Test
    @DisplayName("dogToHumanYears: age 1 returns 15")
    void shouldReturnFifteenForOneYearOldDog() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        int result = calculator.dogToHumanYears(1);
        //Assert
        assertEquals(15, result);

    }

    @Test
    @DisplayName("dogToHumanYears: age 2 returns 24")
    void shouldReturnTwentyFourForTwoYearOldDog() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        int result = calculator.dogToHumanYears(2);
        //Assert
        assertEquals(24, result);
    }

    @Test
    @DisplayName("dogToHumanYears: age 5 returns 39")
    void shouldCalculateCorrectlyForOlderDog() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        int result = calculator.dogToHumanYears(5);
        //Assert
        assertEquals(39, result);
    }

    @Test
    @DisplayName("dogToHumanYears: negative age throws IllegalArgumentException")
    void shouldThrowForNegativeDogAge() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act & Assert
        IllegalArgumentException exception  = assertThrows(IllegalArgumentException.class,
                () -> calculator.dogToHumanYears(-1));
        assertTrue(exception.getMessage().contains("negative"));
    }

    // --- isBaby() ---

    @Test
    @DisplayName("isBaby: age 0 returns true")
    void shouldReturnTrueForAgZero() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        boolean result = calculator.isBaby(0);
        //Assert
        assertTrue(result);

    }

    @Test
    @DisplayName("isBaby: age 1 returns false")
    void shouldReturnFalseForAgeOne() {
        //Arrange
        // Nothing needed because calculator is created in @BeforeEach
        //Act
        boolean result = calculator.isBaby(1);
        //Assert
        assertFalse(result);
    }
}
