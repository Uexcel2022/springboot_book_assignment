package com.uexcel.assigment.book.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.Serial;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BooKISBAlreadyExist extends RuntimeException{
    public BooKISBAlreadyExist(String message) {super(message);}
}
