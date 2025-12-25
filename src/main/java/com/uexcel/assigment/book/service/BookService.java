package com.uexcel.assigment.book.service;

import com.uexcel.assigment.book.dto.BookDto;

import java.util.List;

public interface BookService {
 public BookDto getBook(String isbn);

 public List<BookDto> getAllBooks();

 public BookDto createBook(BookDto bookDto);

 public void updateBook(BookDto bookDto,String isbn);

 public void deleteBook(String isbn);

 public List<BookDto> getBooksByAuthor(String author);

}
