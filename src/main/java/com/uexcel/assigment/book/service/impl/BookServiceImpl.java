package com.uexcel.assigment.book.service.impl;

import com.uexcel.assigment.book.dto.BookDto;
import com.uexcel.assigment.book.dto.DtoMapper;
import com.uexcel.assigment.book.exception.BooKISBAlreadyExist;
import com.uexcel.assigment.book.exception.BookISBNotFoundException;
import com.uexcel.assigment.book.repository.BookRepository;
import com.uexcel.assigment.book.repository.entity.Book;
import com.uexcel.assigment.book.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class BookServiceImpl implements BookService {
    private BookRepository bookRepository;
    /**
     * @param isbn
     * @return
     */
    @Override
    public BookDto getBook(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BookISBNotFoundException("Book not found with ISBN: " + isbn)
                );
        return DtoMapper.toBookDto(book);
    }

    /**
     * @return
     */
    @Override
    public List<BookDto> getAllBooks() {
        return List.of();
    }

    /**
     * @param bookDto
     * @return
     */
    @Override
    public BookDto createBook(BookDto bookDto) {
        checkISBNExist(bookDto.getIsbn());
        return DtoMapper.toBookDto(bookRepository.save(DtoMapper.toBook(bookDto)));
    }

    /**
     * @param bookDto
     * @param isbn
     */
    @Override
    public void updateBook(BookDto bookDto, String isbn) {

    }

    /**
     * @param isbn
     */
    @Override
    public void deleteBook(String isbn) {

    }

    /**
     * @param author
     * @return
     */
    @Override
    public List<BookDto> getBooksByAuthor(String author) {
        return List.of();
    }

    private void checkISBNExist(String isbn) {
        Book cBook = bookRepository.
                findByIsbn(isbn).orElse(null);
        if (cBook != null) {
            throw new BooKISBAlreadyExist(
                    "ISBN: %s already exist: ".formatted(isbn)
            );
        }
    }
}
