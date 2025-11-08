package ru.panov.SecondJavaLabApp.model;

import lombok.Builder;
import lombok.Data;
import ru.panov.SecondJavaLabApp.model.enums.Codes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorCodes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorMessages;

@Data
@Builder
public class Response {
    private String uid;
    private String operationUid;
    private String systemTime;
    private Codes code;
    private ErrorCodes errorCode;
    private ErrorMessages errorMessage;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", code='" + code.getName() + '\'' +
                ", errorCode=" + errorCode.getName() +
                ", errorMessage=" + errorMessage.getName() +
                '}';
    }
}
