package com.irctc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.irctc.response.ErrorResponse;

@RestControllerAdvice
public class CommonExceptionHandler 
{
    @ExceptionHandler(InsufficientBalanceException.class)

    //public ResponseEntity<String> handleInsufficientBalanceException(InsufficientBalanceException balanceException)
    public ResponseEntity<ErrorResponse> handleInsufficientBalanceException(InsufficientBalanceException balanceException)
    {
    	ErrorResponse response = new ErrorResponse("BE-120", balanceException.getMessage());
    	//This block will get executed if InsufficientBalanceException
    	// return ResponseEntity.status(HttpStatus.OK).body(balanceException.getMessage());
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @ExceptionHandler(Exception.class)
    public void handleException(Exception exception)
    {
    	//This block will get executed if Exception other than InsufficientBalanceException comes this will be handled here 
    }
}
