package ru.panov.SecondJavaLabApp.controller;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.validation.BindingResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import ru.panov.SecondJavaLabApp.exception.UnsupportedCodeException;
import ru.panov.SecondJavaLabApp.exception.ValidationFailedException;
import ru.panov.SecondJavaLabApp.model.Request;
import ru.panov.SecondJavaLabApp.model.Response;
import ru.panov.SecondJavaLabApp.model.enums.Codes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorCodes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorMessages;
import ru.panov.SecondJavaLabApp.service.interfaces.ValidationService;
import ru.panov.SecondJavaLabApp.util.DateTimeUtil;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
@Slf4j
@RestController
public class MyController {
    private final ValidationService validationService;
    @Autowired
    public MyController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request,
                                             @RequestHeader HttpHeaders headers,
                                             BindingResult bindingResult){

        String timestampStr = headers.getFirst("X-Timestamp");
        Instant requestTimeInstant = Instant.parse(timestampStr);
        Instant S2TimeInstant = Instant.now();
        Duration duration = Duration.between(requestTimeInstant, S2TimeInstant);
        log.info("Execution time in millis: {}", duration.toMillis());
        log.info("Execution time in seconds: {}", duration.toSeconds());

        log.info("request: {}", request);
        // SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm: ss.SSS'Z'");
        Response response = Response.builder().uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
        log.info("Инициализирован Response {}", response);
        try {
            validationService.isValid(bindingResult);
            log.info("Проведена валидация");
            if ("123".equals(request.getUid())) {
                throw new UnsupportedCodeException("UID 123 не поддерживается");
            }
        } catch (ValidationFailedException e) {
            response.setCode(Codes.FAILED);
            response.setErrorCode(ErrorCodes.VALIDATION_EXCEPTION);
            response.setErrorMessage(ErrorMessages.VALIDATION);
            log.error("error: {}",response);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (UnsupportedCodeException e) {
            response.setCode(Codes.FAILED);
            response.setErrorCode(ErrorCodes.UNSUPPORTED_EXCEPTION);
            response.setErrorMessage(ErrorMessages.UNSUPPORTED);
            log.error("error: {}",response);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            response.setCode(Codes.FAILED);
            response.setErrorCode(ErrorCodes.UNKNOWN_EXCEPTION);
            response.setErrorMessage(ErrorMessages.UNKNOWN);
            log.error("error: {}",response);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
