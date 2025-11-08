package ru.panov.SecondJavaLabApp.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.panov.SecondJavaLabApp.model.Request;
import ru.panov.SecondJavaLabApp.service.interfaces.ModifyRequestService;

import java.time.Instant;

@Service
@Qualifier("ModifySystemNameRequestService")
public class ModifySystemNameRequestService  implements ModifyRequestService {
    @Override
    public void modify(Request request){
        request.setSystemName("Service 1");
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Timestamp", Instant.now().toString());

        HttpEntity<Request> httpEntity = new HttpEntity<>(request, headers);
        new RestTemplate().exchange( "http://localhost:8084/feedback",
                HttpMethod.POST,
                httpEntity,
                new ParameterizedTypeReference<>() {
                });
    }

}