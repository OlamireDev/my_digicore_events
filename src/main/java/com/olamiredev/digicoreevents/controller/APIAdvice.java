package com.olamiredev.digicoreevents.controller;

import com.olamiredev.digicoreevents.data.exception.AlreadyExistsException;
import com.olamiredev.digicoreevents.data.exception.BadRequestException;
import com.olamiredev.digicoreevents.data.exception.NotFoundException;
import com.olamiredev.digicoreevents.data.exception.OverBookedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class APIAdvice {

    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<String> handleAlreadyExistsException(AlreadyExistsException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<String> handleBadRequestException(BadRequestException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handleNotFoundException(NotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(OverBookedException.class)
    public ResponseEntity<String> handleOverBookedException(OverBookedException e){
        return ResponseEntity.unprocessableEntity().body(e.getMessage());
    }

}
