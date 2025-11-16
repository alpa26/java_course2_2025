package ru.panov.SecondJavaLabApp.model.enums;

import lombok.Getter;

public enum Positions {
    DEV(2.2,false),
    HR(1.2,false),
    TL(2.6,true),
    PO(1.9,false),
    TPM(1.8,true),
    CTO(3.0,false)
    ;

    @Getter
    private final double positionCoefficient;
    @Getter
    private final boolean isManager;

    Positions(double positionCoefficient, boolean isManager) {
        this.positionCoefficient = positionCoefficient;
        this.isManager = isManager;
    }

}
