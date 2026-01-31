package com.santi.LiteAlura.model;

import jakarta.persistence.*;

@Entity
@Table(name="books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String language;
    private Integer downloadCount;
    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    public Book() {
    }

    public Book(BookData bookData) {
        this.title = bookData.title();
        if (bookData.authors() != null && !bookData.authors().isEmpty()) { 
            this.author = new Author(bookData.authors().get(0)); 
        }
        if (bookData.language() != null && !bookData.language().isEmpty()) { 
            this.language = bookData.language().get(0);
        } 
        else 
        { this.language = "desconocido";
        }
        this.downloadCount = bookData.downloadCount();
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getDownloadCount() {
        return downloadCount;
    }

    public void setDownloadCount(Integer downloadCount) {
        this.downloadCount = downloadCount;
    }


    @Override
    public String toString() {
        return """
                ------------------------------
                NOMBRE LIBRO: %s
                NOMBRE AUTOR: %s
                NUMERO DE DESCARGAS: %d
                LENGUAJE: %s
                """.formatted(this.title,this.author.getName(),this.downloadCount,this.language);
    }
}

