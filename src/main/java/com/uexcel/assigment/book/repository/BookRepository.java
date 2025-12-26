package com.uexcel.assigment.book.repository;

import com.uexcel.assigment.book.repository.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);

    @Query("select b from Book b where b.authors like %:authorName% ")
    List<Book> findBookByAuthorName(@Param("authorName") String authorName);

}
