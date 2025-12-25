package com.uexcel.assigment.book.dto;

import com.uexcel.assigment.book.repository.entity.Book;

public class DtoMapper {
    public static BookDto toBookDto(Book book) {
        BookDto bookDto = new BookDto();
        bookDto.setBookTitle(book.getBookTitle());
        bookDto.setAuthors(book.getAuthors());
        bookDto.setPublisher(book.getPublisher());
        bookDto.setIsbn(book.getIsbn());
        bookDto.setYearPublished(book.getYearPublished());
        bookDto.setPrice(book.getPrice());
        return bookDto;
    }
    public static Book toBook(BookDto bookDto) {
        Book book = new Book();
        book.setAuthors(bookDto.getAuthors());
        book.setBookTitle(bookDto.getBookTitle());
        book.setPublisher(bookDto.getPublisher());
        book.setIsbn(bookDto.getIsbn());
        book.setYearPublished(bookDto.getYearPublished());
        book.setPrice(bookDto.getPrice());
        return book;
    }
}
