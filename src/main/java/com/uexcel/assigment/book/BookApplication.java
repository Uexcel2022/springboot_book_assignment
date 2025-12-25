package com.uexcel.assigment.book;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.naming.TimeLimitExceededException;
import java.util.TimeZone;

@SpringBootApplication
public class BookApplication {

    public static void main(String[] args) {

//        TimeZone.setDefault(TimeZone.getTimeZone("Africa/Lagos"));

        SpringApplication.run(BookApplication.class, args);
    }

}
