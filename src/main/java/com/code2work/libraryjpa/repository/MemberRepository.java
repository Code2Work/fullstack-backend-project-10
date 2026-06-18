package com.code2work.libraryjpa.repository;

import com.code2work.libraryjpa.entity.Member;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Üye repository — EntityManager ile manuel.
 */
@Repository
@Transactional
public class MemberRepository {

    @PersistenceContext
    private EntityManager em;

    public Member save(Member member) {
        // TODO 8: em.persist(member) ile kaydet, member'ı döndür.
        return null; // TODO: güncelle
    }

    public Member findById(Long id) {
        // TODO 9: em.find(Member.class, id) ile getir ve döndür.
        return null; // TODO: güncelle
    }
}
