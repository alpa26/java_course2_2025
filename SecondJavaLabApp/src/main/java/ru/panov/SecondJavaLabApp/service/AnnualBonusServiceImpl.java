package ru.panov.SecondJavaLabApp.service;
import java.time.Year;

import org.springframework.stereotype.Service;
import ru.panov.SecondJavaLabApp.model.enums.Positions;
import ru.panov.SecondJavaLabApp.service.interfaces.AnnualBonusService;

@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {
    public double calculate(Positions positions, double salary, double bonus, int workDays,int year){
        if(Year.of(year).isLeap())
            return salary * bonus * 366 * positions.getPositionCoefficient() / workDays ;
        else
            return salary * bonus * 365 * positions.getPositionCoefficient() / workDays ;
    }
}
