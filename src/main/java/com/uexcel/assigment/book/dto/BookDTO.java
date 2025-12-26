package com.uexcel.assigment.book.dto;
import lombok.Data;

@Data
public class BookDTO {
    private String bookTitle;
    private String authors;
    private String publisher;
    private String isbn;
    private int yearPublished;
    private double price;
}
