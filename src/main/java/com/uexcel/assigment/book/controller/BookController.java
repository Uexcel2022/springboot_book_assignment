package com.uexcel.assigment.book.controller;

import com.uexcel.assigment.book.dto.BookDTO;
import com.uexcel.assigment.book.service.impl.BookServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/books",produces = MediaType.APPLICATION_JSON_VALUE)
public class BookController {
    private BookServiceImpl bookServiceImpl;

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDto) {
        BookDTO createdBookDTO = bookServiceImpl.createBook(bookDto);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri().path("/{isbn}")
                .buildAndExpand(createdBookDTO.getIsbn()).toUri();
       return ResponseEntity.created(location).body(createdBookDTO);
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable String isbn) {
        return ResponseEntity.ok().body(bookServiceImpl.getBook(isbn));
    }

    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok()
                .body(bookServiceImpl.getAllBooks());
    }

    @GetMapping(params = "authorName")
    public ResponseEntity<List<BookDTO>> getAllBooksByAuthor(@RequestParam String authorName) {
        return ResponseEntity.ok()
                .body(bookServiceImpl.getBooksByAuthor(authorName));
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<String> updateBook(@PathVariable String isbn, @RequestBody BookDTO bookDto) {
        bookServiceImpl.updateBook(bookDto, isbn);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<String> deleteBook(@PathVariable String isbn){
        bookServiceImpl.deleteBook(isbn);
        return ResponseEntity.noContent().build();
    }


    @RequestMapping(params = "authorName", method = RequestMethod.OPTIONS)
    public ResponseEntity<BookDTO> optionIndividualRequestParam() {
        return ResponseEntity.ok()
                .allow(HttpMethod.GET,HttpMethod.HEAD).build();
    }

    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<BookDTO> optionInCollection() {
        return ResponseEntity.ok()
                .allow(HttpMethod.GET,HttpMethod.HEAD,HttpMethod.POST,HttpMethod.DELETE).build();
    }

    @RequestMapping(value = "/{isbn}", method = RequestMethod.OPTIONS)
    public ResponseEntity<BookDTO> optionIndividualPathVariable(@PathVariable String isbn) {
        return ResponseEntity.ok()
                .allow(HttpMethod.GET,HttpMethod.HEAD,HttpMethod.PUT,HttpMethod.DELETE).build();
    }



    @PostMapping("/{isbn}")
    public ResponseEntity<String> postNotSupportMethod(@PathVariable String isbn) {
       return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }

    @PutMapping
    public ResponseEntity<String> putNotSupportMethod() {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }

}
