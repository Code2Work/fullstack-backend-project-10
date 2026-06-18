package com.code2work.libraryjpa.repository;

import com.code2work.libraryjpa.entity.Borrow;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Ödünç repository — EntityManager ile manuel. İlişki üzerinden JPQL ve aggregate.
 */
@Repository
@Transactional
public class BorrowRepository {

    @PersistenceContext
    private EntityManager em;

    public Borrow save(Borrow borrow) {
        // TODO 10: em.persist(borrow) ile kaydet, borrow'u döndür.
        return null; // TODO: güncelle
    }

    public Borrow findById(Long id) {
        // TODO 11: em.find(Borrow.class, id) ile getir ve döndür.
        return null; // TODO: güncelle
    }

    /** Bir üyenin ödünç kayıtları (@ManyToOne üzerinden JPQL). */
    public List<Borrow> findByMemberId(Long memberId) {
        // TODO 12: JPQL "SELECT br FROM Borrow br WHERE br.member.id = :mid",
        //          setParameter("mid", memberId), getResultList() döndür.
        return List.of(); // TODO: güncelle
    }

    /** Bir kitabın kaç kez ödünç alındığı (aggregate COUNT). */
    public long countByBookId(Long bookId) {
        // TODO 13: JPQL "SELECT COUNT(br) FROM Borrow br WHERE br.book.id = :bid" (Long.class),
        //          setParameter("bid", bookId), getSingleResult() döndür.
        return 0; // TODO: güncelle
    }
}
