package ru.panov.SecondJavaLabApp.controller;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.validation.BindingResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.panov.SecondJavaLabApp.exception.UnsupportedCodeException;
import ru.panov.SecondJavaLabApp.exception.ValidationFailedException;
import ru.panov.SecondJavaLabApp.handlers.ErrorHandler;
import ru.panov.SecondJavaLabApp.model.Request;
import ru.panov.SecondJavaLabApp.model.Response;
import ru.panov.SecondJavaLabApp.service.RequestProcessingService;
import ru.panov.SecondJavaLabApp.service.interfaces.ModifyRequestService;
import ru.panov.SecondJavaLabApp.service.interfaces.ModifyResponseService;

import java.util.Date;
@Slf4j
@RestController
public class MyController {
    private final RequestProcessingService requestProcessingService;
    private final ModifyRequestService modifyRequestService;
    private final ModifyResponseService modifyResponseService;
    private final ErrorHandler errorHandler;

    @Autowired
    public MyController(RequestProcessingService requestProcessingService,
                        @Qualifier("ModifySourceRequestService") ModifyRequestService modifyRequestService,
                        @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifyResponseService,
                        ErrorHandler errorHandler) {
        this.requestProcessingService = requestProcessingService;
        this.modifyRequestService = modifyRequestService;
        this.modifyResponseService = modifyResponseService;
        this.errorHandler = errorHandler;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request, BindingResult bindingResult) {

        log.info("request: {}", request);
        Response response = requestProcessingService.processValidRequest(request);
        log.info("Инициализирован Response {}", response);

        try {
            requestProcessingService.validateRequest(request, bindingResult);
            log.info("Проведена валидация");
            //modifyResponseService.modify(response);
            //modifyRequestService.modify(request);
            return ResponseEntity.ok(response);
        } catch (ValidationFailedException e) {
            return errorHandler.handleValidationError(response, e);
        } catch (UnsupportedCodeException e) {
            return errorHandler.handleUnsupportedCodeError(response, e);
        } catch (Exception e) {
            return errorHandler.handleUnknownError(response, e);
        }
    }
}
