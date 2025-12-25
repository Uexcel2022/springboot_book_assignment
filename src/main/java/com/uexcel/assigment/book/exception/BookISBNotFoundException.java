package com.uexcel.assigment.book.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class BookISBNotFoundException extends RuntimeException {
    public BookISBNotFoundException(String message) {super(message);}

}
