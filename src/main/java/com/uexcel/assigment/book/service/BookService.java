package com.uexcel.assigment.book.service;

import com.uexcel.assigment.book.dto.BookDTO;

import java.util.List;

public interface BookService {
 BookDTO getBook(String isbn);

 List<BookDTO> getAllBooks();

 BookDTO createBook(BookDTO bookDto);

 void updateBook(BookDTO bookDto, String isbn);

 void deleteBook(String isbn);

 List<BookDTO> getBooksByAuthor(String authorName);

}
