package com.code2work.libraryjpa.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Yazar entity'si. Bir yazarın birden çok kitabı olabilir; bir kitabın da birden
 * çok yazarı → @ManyToMany. Bu taraf "mappedBy" ile ilişkinin TERS (inverse) tarafı;
 * join tablosunu Book sahiplenir.
 */
@Entity
public class Writer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToMany(mappedBy = "writers")
    private List<Book> books = new ArrayList<>();

    public Writer() {
    }

    public Writer(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}
