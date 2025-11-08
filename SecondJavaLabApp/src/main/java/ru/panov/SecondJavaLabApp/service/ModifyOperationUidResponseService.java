package ru.panov.SecondJavaLabApp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation. Qualifier;
import org. springframework.stereotype.Service;
import ru.panov.SecondJavaLabApp.model.Response;
import ru.panov.SecondJavaLabApp.service.interfaces.ModifyResponseService;

import java.util. UUID;
@Slf4j
@Service
@Qualifier("ModifyOperationUidResponseService")
public class ModifyOperationUidResponseService
        implements ModifyResponseService {
    @Override
    public Response modify(Response response) {
            UUID uuid = UUID. randomUUID();
            response.setOperationUid(uuid.toString());
            log.info("В Response заполнено поле OperationUid");
            return response;
    }
}
