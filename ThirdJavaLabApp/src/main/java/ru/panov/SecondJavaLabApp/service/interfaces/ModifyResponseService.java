package ru.panov.SecondJavaLabApp.service.interfaces;

import org.springframework.stereotype. Service;
import ru.panov.SecondJavaLabApp.model.Response;

@Service
public interface ModifyResponseService {
    Response modify(Response response);
}