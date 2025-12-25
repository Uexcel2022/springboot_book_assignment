package com.uexcel.assigment.book.service;

import com.uexcel.assigment.book.dto.BookDto;

import java.util.List;

public interface BookService {
 BookDto getBook(String isbn);

 List<BookDto> getAllBooks();

 BookDto createBook(BookDto bookDto);

 void updateBook(BookDto bookDto,String isbn);

 void deleteBook(String isbn);

 List<BookDto> getBooksByAuthor(String author);

}
