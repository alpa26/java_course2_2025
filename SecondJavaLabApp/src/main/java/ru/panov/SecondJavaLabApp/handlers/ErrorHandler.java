package ru.panov.SecondJavaLabApp.handlers;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import ru.panov.SecondJavaLabApp.model.Response;
import ru.panov.SecondJavaLabApp.model.enums.Codes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorCodes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorMessages;

@Component
@Slf4j
public class ErrorHandler {

    public ResponseEntity<Response> handleValidationError(Response response, Exception e) {
        return handleError(response, Codes.FAILED, ErrorCodes.VALIDATION_EXCEPTION,
                ErrorMessages.VALIDATION, HttpStatus.BAD_REQUEST, e);
    }

    public ResponseEntity<Response> handleUnsupportedCodeError(Response response, Exception e) {
        return handleError(response, Codes.FAILED, ErrorCodes.UNSUPPORTED_EXCEPTION,
                ErrorMessages.UNSUPPORTED, HttpStatus.BAD_REQUEST, e);
    }

    public ResponseEntity<Response> handleUnknownError(Response response, Exception e) {
        return handleError(response, Codes.FAILED, ErrorCodes.UNKNOWN_EXCEPTION,
                ErrorMessages.UNKNOWN, HttpStatus.INTERNAL_SERVER_ERROR, e);
    }

    private ResponseEntity<Response> handleError(Response response, Codes code,
                                                 ErrorCodes errorCode, ErrorMessages errorMessage,
                                                 HttpStatus status, Exception e) {
        response.setCode(code);
        response.setErrorCode(errorCode);
        response.setErrorMessage(errorMessage);
        log.error("Ошибка обработки запроса: {}", response, e);
        return new ResponseEntity<>(response, status);
    }
}
