package ru.itmo.web.lab4.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.itmo.web.lab4.model.InvalidPointException;

/**
 * Turns an invalid point into a 400 page, for every controller.
 */
@ControllerAdvice
public class InvalidPointHandler {

    @ExceptionHandler(InvalidPointException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handle(InvalidPointException exception, Model model){
        model.addAttribute("message", exception.getMessage());
        return "error";
    }
}
