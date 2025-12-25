package com.uexcel.assigment.book.controller;

import com.uexcel.assigment.book.dto.BookDto;
import com.uexcel.assigment.book.service.impl.BookServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/books",produces = "application/json")
public class BookController {
    private BookServiceImpl bookServiceImpl;

    @PostMapping
    public ResponseEntity<BookDto> createBook(@RequestBody BookDto bookDto) {
        BookDto createdBookDto = bookServiceImpl.createBook(bookDto);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri().path("/{isbn}")
                .buildAndExpand(createdBookDto.getIsbn()).toUri();
       return ResponseEntity.created(location).body(createdBookDto);
    }


    @GetMapping("/{isbn}")
    public ResponseEntity<BookDto> getBookById(@PathVariable String isbn) {
        return ResponseEntity.ok().body(bookServiceImpl.getBook(isbn));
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
