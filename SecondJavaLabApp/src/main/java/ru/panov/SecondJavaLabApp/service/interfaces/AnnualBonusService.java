package ru.panov.SecondJavaLabApp.service.interfaces;


import org.springframework.stereotype.Service;
import ru.panov.SecondJavaLabApp.model.enums.Positions;

@Service
public interface AnnualBonusService {
    double calculate(Positions positions, double salary, double bonus, int workDays, int year);
}
