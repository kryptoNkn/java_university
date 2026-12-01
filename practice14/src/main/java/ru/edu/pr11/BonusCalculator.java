package ru.edu.pr11;
public class BonusCalculator {
    public static final double KPI_THRESHOLD = 80.0;
    public static final double RATE_HIGH = 0.15;
    public static final double RATE_LOW = 0.05;
    public static final double RATING_BONUS = 0.45;
    public static final int EXCELLENT_RATING = 5;
    public static final int SENIORITY_YEARS = 5;
    public static final double SENIORITY_BONUS = 0.02;

    public double calculate(EmployeePerformance p) {
        if(p == null) {
            throw new IllegalArgumentException("требуется выполнение");
        }

        if(p.salary() < 0) {
            throw new IllegalArgumentException("заработная плата не должна быть отрицательной");
        }

        if(p.kpiPercent() < 0) {
            throw new IllegalArgumentException("показатель kpi не должен быть отрицательным");
        }

        if(p.years() < 0) {
            throw new IllegalArgumentException("годы не должны быть отрицательными");
        }

        if(p.rating() < 1 || p.rating() > 5) {
            throw new IllegalArgumentException("рейтинг должен быть в диапазоне от 1 до 5");
        }

        double rate = p.kpiPercent() >= KPI_THRESHOLD ? RATE_HIGH : RATE_LOW;

        if(p.rating() == EXCELLENT_RATING) {
            rate += RATING_BONUS;
        }

        if(p.years() > SENIORITY_YEARS) {
            rate += SENIORITY_BONUS;
        }

        return p.salary() * rate;
    }
}