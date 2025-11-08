package ru.panov.SecondJavaLabApp.service.interfaces;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.panov.SecondJavaLabApp.exception.ValidationFailedException;

@Service
public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
