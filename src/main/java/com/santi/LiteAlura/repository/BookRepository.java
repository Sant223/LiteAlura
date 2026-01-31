package com.santi.LiteAlura.repository;

import com.santi.LiteAlura.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    long countByLanguage(String language);
    boolean existsByTitle(String title);
    List<Book> findByLanguage(String language);
}
