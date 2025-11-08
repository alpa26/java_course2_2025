package ru.panov.SecondJavaLabApp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory. annotation. Qualifier;
import org.springframework.stereotype. Service;
import ru.panov.SecondJavaLabApp.model.Response;
import ru.panov.SecondJavaLabApp.service.interfaces.ModifyResponseService;
import ru.panov.SecondJavaLabApp.util.DateTimeUtil;

import java.util. Date;
@Slf4j
@Service
@Qualifier("ModifySystemTimeResponseService")
public class ModifySystemTimeResponseService
             implements ModifyResponseService {
    @Override
    public Response modify(Response response) {
        log.info("В Response заполнено поле SystemTime");
        response.setSystemTime(DateTimeUtil.getCustomFormat().format(new Date()));
        return response;
    }
}