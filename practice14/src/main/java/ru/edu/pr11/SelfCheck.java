package ru.edu.pr11;
public class SelfCheck {
    public static void main(String[] args) {
        boolean ok = false;

        try {
            BonusCalculator c = new BonusCalculator();
            double low = c.calculate(new EmployeePerformance(100_000, 79.99, 4, 2));
            double high = c.calculate(new EmployeePerformance(100_000, 80.00, 4, 2));
            double withRating = c.calculate(new EmployeePerformance(100_000, 80, 5, 2));
            boolean threw = false;

            try {
                c.calculate(new EmployeePerformance(-1, 80, 4, 2));
            } catch (IllegalArgumentException e) {
                threw = true;
            }
            ok = Math.abs(low - 5_000) < 0.01 && Math.abs(high - 15_000) < 0.01 && Math.abs(withRating - 60_000) < 0.01 && threw && low != high;

        } catch (Exception e) {
            System.out.println("исключение FAIL " + e.getMessage());
        }

        System.out.println(ok ? "PASS" : "FAIL завершить методы TODO");
    }
}