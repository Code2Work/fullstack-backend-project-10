package com.code2work.libraryjpa.repository;

import com.code2work.libraryjpa.entity.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Kitap repository — EntityManager ile manuel. JPQL sorguları içerir.
 */
@Repository
@Transactional
public class BookRepository {

    @PersistenceContext
    private EntityManager em;

    public Book save(Book book) {
        // TODO 3: em.persist(book) ile kaydet, book'u döndür.
        return null; // TODO: güncelle
    }

    public Book findById(Long id) {
        // TODO 4: em.find(Book.class, id) ile getir ve döndür.
        return null; // TODO: güncelle
    }

    /** Tüm kitaplar (JPQL). */
    public List<Book> findAll() {
        // TODO 5: em.createQuery("SELECT b FROM Book b", Book.class).getResultList() döndür.
        return List.of(); // TODO: güncelle
    }

    /** ISBN'e göre kitap (parametreli JPQL); yoksa null. */
    public Book findByIsbn(String isbn) {
        // TODO 6: JPQL "SELECT b FROM Book b WHERE b.isbn = :isbn", setParameter("isbn", isbn),
        //         getResultList() ile listeyi al; boşsa null, değilse ilk elemanı döndür.
        return null; // TODO: güncelle
    }

    /** Belirli bir yazarın kitapları (@ManyToMany üzerinde JOIN). */
    public List<Book> findByWriterId(Long writerId) {
        // TODO 7: JPQL "SELECT b FROM Book b JOIN b.writers w WHERE w.id = :wid",
        //         setParameter("wid", writerId), getResultList() döndür.
        return List.of(); // TODO: güncelle
    }
}
