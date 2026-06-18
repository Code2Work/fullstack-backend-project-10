package com.code2work.libraryjpa.repository;

import com.code2work.libraryjpa.entity.Writer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Yazar repository — Spring Data JpaRepository DEĞİL; EntityManager ile MANUEL yazılır.
 * (JpaRepository H19'da gelecek.)
 */
@Repository
@Transactional
public class WriterRepository {

    @PersistenceContext
    private EntityManager em;

    public Writer save(Writer writer) {
        // TODO 1: em.persist(writer) ile kaydet, writer'ı döndür.
        return null; // TODO: güncelle
    }

    public Writer findById(Long id) {
        // TODO 2: em.find(Writer.class, id) ile getir ve döndür.
        return null; // TODO: güncelle
    }
}
