package ru.panov.SecondJavaLabApp.service;

import org.junit.jupiter.api.Test;
import ru.panov.SecondJavaLabApp.model.enums.Positions;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class QuarterlyBonusServiceImplTest {
    @Test
    void calculate() {
        Positions position = Positions.TPM;
        double salary = 200000;
        double bonus = 0.2;
        int workDays = 90;
        int quarter = 1;
        int year = 2025;

        double result = new QuarterlyBonusServiceImpl().calculate(position, salary, bonus, workDays, quarter,year);
        double expected = 72000;
        // 200000 * 0.2 * 90 * 1.8 / 90 = 72000
        assertThat(result).isEqualTo(expected);
    }
}