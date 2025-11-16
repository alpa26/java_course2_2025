package ru.panov.SecondJavaLabApp.service;

import org.springframework.stereotype.Service;
import ru.panov.SecondJavaLabApp.model.enums.Positions;
import ru.panov.SecondJavaLabApp.service.interfaces.AnnualBonusService;
import ru.panov.SecondJavaLabApp.service.interfaces.QuarterlyBonusService;

import java.time.Year;


@Service
public class QuarterlyBonusServiceImpl implements QuarterlyBonusService {
    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays, int quarter,int year) {
        switch (quarter){
            case 1:
                if(Year.of(year).isLeap())
                    return salary * bonus * 91 * positions.getPositionCoefficient() / workDays ;
                else
                    return salary * bonus * 90 * positions.getPositionCoefficient() / workDays ;
            case 2:
                return salary * bonus * 91 * positions.getPositionCoefficient() / workDays ;
            default:
                return salary * bonus * 92 * positions.getPositionCoefficient() / workDays ;
        }
    }
}
