package com.uexcel.assigment.book.dto;



import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
public class BookDto {
    private String bookTitle;
    private String authors;
    private String publisher;
    private String isbn;
    private int yearPublished;
    private double price;
}
