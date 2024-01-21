package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.error.ValidationError;

import java.util.HashMap;
import java.util.Locale;

@ControllerAdvice
public class ControllerExceptionHandler {
    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Locale locale = LocaleContextHolder.getLocale();
        BindingResult result = ex.getBindingResult();
        HashMap<String, String> fields = new HashMap<>();

        if(result.hasErrors()) {
            for (FieldError error : result.getFieldErrors()) {
                String fieldName = error.getField();
                String errorMessage = error.getDefaultMessage();
                fields.put(fieldName, errorMessage);
            }
        }

        ValidationError validationError = new ValidationError(
                System.currentTimeMillis(),
                HttpStatus.BAD_REQUEST.value(),
                messageSource.getMessage("error.validation", null, "Validation Error", locale),
                ex.getFieldErrorCount(),
                fields
        );
        return new ResponseEntity<>(validationError, ex.getHeaders(), HttpStatus.BAD_REQUEST);
    }
}