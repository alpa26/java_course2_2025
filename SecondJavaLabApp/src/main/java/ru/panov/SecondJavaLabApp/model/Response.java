package ru.panov.SecondJavaLabApp.model;
import lombok.Builder;
import lombok.Data;
import ru.panov.SecondJavaLabApp.model.enums.Codes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorCodes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorMessages;

@Data
@Builder
public class Response {
    /***
     * Уникальный идентификатор сообщения
     */
    private String uid;
    /***
     * Уникальный идентификатор операции
     */
    private String operationUid;
    /***
     * Время создания сообщения
     */
    private String systemTime;
    /***
     * Код
     */
    private Codes code;
    /***
     * Код ошибки
     */
    private ErrorCodes errorCode;
    /***
     * Сообщение ошибки
     */
    private ErrorMessages errorMessage;
    /***
     * Размер годовой премии
     */
    private double annualBonus;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", code='" + code.getName() + '\'' +
                ", errorCode=" + errorCode.getName() +
                ", errorMessage=" + errorMessage.getName() +
                ", annualBonus=" + annualBonus +
                '}';
    }
}
