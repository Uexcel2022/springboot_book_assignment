package com.uexcel.assigment.book.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class DetailErrorResponse {
    String timestamp;
    int status;
    String error;
    String path;
}
