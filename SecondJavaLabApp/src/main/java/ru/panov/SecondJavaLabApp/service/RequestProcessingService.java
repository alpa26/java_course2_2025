package ru.panov.SecondJavaLabApp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.panov.SecondJavaLabApp.exception.UnsupportedCodeException;
import ru.panov.SecondJavaLabApp.exception.ValidationFailedException;
import ru.panov.SecondJavaLabApp.model.Request;
import ru.panov.SecondJavaLabApp.model.Response;
import ru.panov.SecondJavaLabApp.model.enums.Codes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorCodes;
import ru.panov.SecondJavaLabApp.model.enums.ErrorMessages;
import ru.panov.SecondJavaLabApp.service.interfaces.AnnualBonusService;
import ru.panov.SecondJavaLabApp.service.interfaces.ValidationService;
import ru.panov.SecondJavaLabApp.util.DateTimeUtil;

import java.util.Date;

@Service
@Slf4j
public class RequestProcessingService {

    private final ValidationService validationService;
    private final AnnualBonusService annualBonusService;

    @Autowired
    public RequestProcessingService(ValidationService validationService,
                                    AnnualBonusService annualBonusService) {
        this.validationService = validationService;
        this.annualBonusService = annualBonusService;
    }

    public Response processValidRequest(Request request) {
        double annualBonus = annualBonusService.calculate(
                request.getPositions(), 100000.00, 2.0, 243, 2025);

        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .annualBonus(annualBonus)
                .build();
    }

    public void validateRequest(Request request, BindingResult bindingResult) throws ValidationFailedException, UnsupportedCodeException {
        validationService.isValid(bindingResult);

        if ("123".equals(request.getUid())) {
            throw new UnsupportedCodeException("UID 123 не поддерживается");
        }
    }
}
