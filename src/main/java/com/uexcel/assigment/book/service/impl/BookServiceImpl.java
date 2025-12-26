package com.uexcel.assigment.book.service.impl;

import com.uexcel.assigment.book.dto.BookDTO;
import com.uexcel.assigment.book.dto.DtoMapper;
import com.uexcel.assigment.book.exception.BooKISBAlreadyExist;
import com.uexcel.assigment.book.exception.BookISBNMismatchException;
import com.uexcel.assigment.book.exception.BookISBNotFoundException;
import com.uexcel.assigment.book.repository.BookRepository;
import com.uexcel.assigment.book.repository.entity.Book;
import com.uexcel.assigment.book.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@AllArgsConstructor
@Service
public class BookServiceImpl implements BookService {
    private BookRepository bookRepository;
    /**
     * @param isbn
     * @return BootDTO
     */
    @Override
    public BookDTO getBook(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BookISBNotFoundException(
                                "Book not found with ISBN: " + isbn
                        )
                );
        return DtoMapper.toBookDto(book);
    }

    /**
     * @return list of BootDTO
     */
    @Override
    public List<BookDTO> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        List<BookDTO> bookDTOs = new ArrayList<>();
        books.forEach(book -> bookDTOs.add(DtoMapper.toBookDto(book)));
        return bookDTOs;
    }

    /**
     * @param bookDto
     * @return BootDTO
     */
    @Override
    public BookDTO createBook(BookDTO bookDto) {
        if(checkISBNExist(bookDto.getIsbn())!= null){
                throw new BooKISBAlreadyExist(
                        "ISBN: %s already exist.".formatted(bookDto.getIsbn())
                );
        }
        return DtoMapper.toBookDto(bookRepository
                .save(DtoMapper.toBook(bookDto,new Book())));
    }

    /**
     * @param bookDto
     * @param isbn
     */
    @Override
    public void updateBook(BookDTO bookDto, String isbn) {
        if(!isbn.equals(bookDto.getIsbn())){
            throw new BookISBNMismatchException(
                    "ISBN: %s and %s do not match."
                            .formatted(isbn, bookDto.getIsbn())
            );
        }
        Book book = checkISBNExist(isbn);
        if(book == null){
            throw new BookISBNotFoundException(
                    "No book found with ISBN: %s".formatted(isbn)
            );
        }

        bookRepository.save(DtoMapper.toBook(bookDto,book));
    }

    /**
     * @param isbn
     */
    @Override
    public void deleteBook(String isbn) {
        Book book = checkISBNExist(isbn);
        if(book== null){
            throw new BookISBNotFoundException(
                    "No book found with ISBN: %s".formatted(isbn)
            );
        }
        bookRepository.delete(book);
    }

    /**
     * @param authorName
     * @return List of BootDTO
     */
    @Override
    public List<BookDTO> getBooksByAuthor(String authorName) {
        List<Book> books = bookRepository.findBookByAuthorName(authorName);
        List<BookDTO> bookDTOs = new ArrayList<>();
        books.forEach(book -> bookDTOs.add(DtoMapper.toBookDto(book)));
        return bookDTOs;
    }

    private Book checkISBNExist(String isbn) {
        return bookRepository.
                findByIsbn(isbn).orElse(null);
    }
}
