package com.projects.todo_list.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import java.net.URI;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TodoNotFoundException.class)
    public Object handleTodoNotFound(TodoNotFoundException ex, HttpServletRequest request) {
        if (isHtmlRequest(request)) {
            ModelAndView mv = new ModelAndView("error/404");
            mv.addObject("message", ex.getMessage());
            return mv;
        }
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        pd.setTitle("Todo not found");
        pd.setInstance(URI.create(request.getRequestURI()));
        return pd;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Object handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        if (isHtmlRequest(request)) {
            ModelAndView mv = new ModelAndView("error/400");
            mv.addObject("message", "Invalid data: " + ex.getFieldError().getDefaultMessage());
            return mv;
        }
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                ex.getFieldError().getDefaultMessage());
        pd.setTitle("Validation error");
        pd.setInstance(URI.create(request.getRequestURI()));
        return pd;
    }

    private boolean isHtmlRequest(HttpServletRequest request) {
        String accept = request.getHeader("Accept");
        return accept != null && accept.contains("text/html");
    }
}
