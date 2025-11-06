package com.serviceHive.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

	
	
	@ExceptionHandler(NoHandlerFoundException.class)
	public ResponseEntity<ErrorResponse> handle404(NoHandlerFoundException ex, HttpServletRequest request) {
	    ErrorResponse error = new ErrorResponse(
	        404,
	        "Page not found...you may have entered a wrong path, please check again.",
	        request.getRequestURI()
	    );
	    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}



    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handle403(AccessDeniedException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(403, "Access denied..! You dont have access for this page...", request.getRequestURI());
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

   
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, HttpServletRequest request) {
//        ErrorResponse error = new ErrorResponse(500, "Internal Server Error", request.getRequestURI());
//        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
}
