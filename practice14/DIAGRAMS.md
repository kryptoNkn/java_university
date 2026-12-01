## 1. Activity-диаграмма

```mermaid
flowchart TD
    A[Начало: вход EmployeePerformance p] --> B{p == null?}
    B -->|да| E1[IllegalArgumentException]
    B -->|нет| C{salary < 0?}
    C -->|да| E2[IllegalArgumentException]
    C -->|нет| D{kpiPercent < 0?}
    D -->|да| E3[IllegalArgumentException]
    D -->|нет| F{years < 0?}
    F -->|да| E4[IllegalArgumentException]
    F -->|нет| G{rating < 1 или rating > 5?}
    G -->|да| E5[IllegalArgumentException]
    G -->|нет| H{kpiPercent >= 80?}
    H -->|да| I[rate = 0.15]
    H -->|нет| J[rate = 0.05]
    I --> K{rating == 5?}
    J --> K
    K -->|да| L[rate += 0.45<br/>вариант 8]
    K -->|нет| M{years > 5?}
    L --> M
    M -->|да| N[rate += 0.02]
    M -->|нет| O[bonus = salary * rate]
    N --> O
    O --> P[Вернуть bonus]
    E1 --> Q[Конец с ошибкой]
    E2 --> Q
    E3 --> Q
    E4 --> Q
    E5 --> Q
    P --> R[Конец]
```

## 2. Диаграмма классов

```mermaid
classDiagram
    class EmployeePerformance {
        <<record>>
        +double salary
        +double kpiPercent
        +int rating
        +int years
    }

    class BonusCalculator {
        +double KPI_THRESHOLD
        +double RATE_HIGH
        +double RATE_LOW
        +double RATING_BONUS
        +int EXCELLENT_RATING
        +int SENIORITY_YEARS
        +double SENIORITY_BONUS
        +calculate(p EmployeePerformance) double
    }

    class BonusCalculatorTest {
        -calculator BonusCalculator
        +negativeSalaryMustBeRejected()
        +negativeKpiMustBeRejected()
        +boundaryAtEightyPercent_lowSide()
        +boundaryAtEightyPercent_highSide()
        +excellentRatingAddsVariantEightBonus()
        +typicalCases(...)
    }

    class SelfCheck {
        +main(args String[])$
    }

    BonusCalculator --> EmployeePerformance : использует
    BonusCalculatorTest --> BonusCalculator : тестирует
    BonusCalculatorTest --> EmployeePerformance : создаёт
    SelfCheck --> BonusCalculator : запускает
    SelfCheck --> EmployeePerformance : создаёт
```