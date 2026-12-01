package ru.edu.pr11;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
class BonusCalculatorTest {
    private final BonusCalculator calculator = new BonusCalculator();

    @Test
    void negativeSalaryMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(-1, 80, 4, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeKpiMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(100_000, -1, 4, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeYearsMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80, 4, -1);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void invalidRatingMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80, 0, 2);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void nullPerformanceMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(null));
    }

    @Test
    void boundaryAtEightyPercent_lowSide() {
        EmployeePerformance p = new EmployeePerformance(100_000, 79.99, 4, 2);
        assertEquals(5_000.0, calculator.calculate(p), 0.0001);
    }

    @Test
    void boundaryAtEightyPercent_highSide() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80.00, 4, 2);
        assertEquals(15_000.0, calculator.calculate(p), 0.0001);
    }

    @Test
    void justAboveKpiThreshold() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80.01, 4, 2);
        assertEquals(15_000.0, calculator.calculate(p), 0.0001);
    }

    @Test
    void seniorityBoundary_fiveYearsNoExtra() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80, 4, 5);
        assertEquals(15_000.0, calculator.calculate(p), 0.0001);
    }

    @Test
    void seniorityBoundary_sixYearsGetsExtra() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80, 4, 6);
        assertEquals(17_000.0, calculator.calculate(p), 0.0001);
    }

    @Test
    void excellentRatingAddsVariantEightBonus() {
        EmployeePerformance p = new EmployeePerformance(100_000, 80, 5, 2);
        assertEquals(60_000.0, calculator.calculate(p), 0.0001);
    }

    @Test
    void typicalHighKpiRatingAndSeniority() {
        EmployeePerformance p = new EmployeePerformance(100_000, 100, 5, 6);
        assertEquals(62_000.0, calculator.calculate(p), 0.0001);
    }

    @ParameterizedTest
    @CsvSource({ "100000, 50, 3, 1, 5000", "100000, 80, 4, 2, 15000", "200000, 90, 5, 10, 124000" })
    void typicalCases(double salary, double kpi, int rating, int years, double expected) {
        EmployeePerformance p = new EmployeePerformance(salary, kpi, rating, years);
        assertEquals(expected, calculator.calculate(p), 0.0001);
    }
}