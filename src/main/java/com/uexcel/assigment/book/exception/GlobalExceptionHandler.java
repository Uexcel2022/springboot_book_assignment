package com.uexcel.assigment.book.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookISBNotFoundException.class)
    public ResponseEntity<DetailErrorResponse> bookISBNNotFoundOnGet(
            BookISBNotFoundException ex, WebRequest webRequest) {
        return new ResponseEntity<>(
                new DetailErrorResponse( getTime(),StatusCode.NOT_FOUND, ex.getMessage(),
                        webRequest.getDescription(false).split("=")[1]

                ),

                HttpStatus.NOT_FOUND

        );
    }

    @ExceptionHandler(BookISBNMismatchException.class)
    public ResponseEntity<DetailErrorResponse> bookISBNMismatchException(
            BookISBNMismatchException ex, WebRequest webRequest) {
        return new ResponseEntity<>(
                new DetailErrorResponse( getTime(),StatusCode.BAD_REQUEST, ex.getMessage(),
                        webRequest.getDescription(false).split("=")[1]
                ),

                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(BooKISBAlreadyExist.class)
    public ResponseEntity<DetailErrorResponse> booKISBAlreadyExistOnPostAndPut(
            BooKISBAlreadyExist ex, WebRequest webRequest) {
        return new ResponseEntity<>(
                new DetailErrorResponse( getTime(),StatusCode.CONFLICT, ex.getMessage(),
                        webRequest.getDescription(false).split("=")[1]

                ),

                HttpStatus.CONFLICT

        );

    }



    @ExceptionHandler(Exception.class)
    public ResponseEntity<DetailErrorResponse> exception(Exception ex, WebRequest webRequest) {
        int code = StatusCode.INTERNAL_SERVER_ERROR;
        String message = "Internal Server Error";
       String[] msgList = ex.getMessage().split(" ");
        List<String> status = Arrays.asList(msgList);

        if (ex.getMessage().startsWith("No static resource")) {
            code = StatusCode.BAD_REQUEST;
            message =  webRequest.getDescription(false) + " does not exist";
        }

        if (status.contains("supported")) {
            code = StatusCode.NOT_SUPPORTED;
            message =  ex.getMessage();
        }

        return new ResponseEntity<>(
           new DetailErrorResponse(getTime(),code,message,
                   webRequest.getDescription(false).split("=")[1]),
                HttpStatus.valueOf(code)
        );
    }

    private String getTime(){
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss z");
        return sdf.format(new Date());
    }
}
