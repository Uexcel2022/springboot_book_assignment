package com.uexcel.assigment.book.dto;

import com.uexcel.assigment.book.repository.entity.Book;

public class DtoMapper {
    public static BookDTO toBookDto(Book book) {
        BookDTO bookDto = new BookDTO();
        bookDto.setBookTitle(book.getBookTitle());
        bookDto.setAuthors(book.getAuthors());
        bookDto.setPublisher(book.getPublisher());
        bookDto.setIsbn(book.getIsbn());
        bookDto.setYearPublished(book.getYearPublished());
        bookDto.setPrice(book.getPrice());
        return bookDto;
    }
    public static Book toBook(BookDTO bookDto,Book book) {
        book.setAuthors(bookDto.getAuthors());
        book.setBookTitle(bookDto.getBookTitle());
        book.setPublisher(bookDto.getPublisher());
        book.setIsbn(bookDto.getIsbn());
        book.setYearPublished(bookDto.getYearPublished());
        book.setPrice(bookDto.getPrice());
        return book;
    }
}
