package com.code2work.libraryjpa.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Üye entity'si. Bir üyenin birden çok ödünç kaydı (Borrow) olabilir → @OneToMany.
 * İlişkiyi Borrow sahiplenir (member alanı), bu taraf "mappedBy" ile ters taraf.
 */
@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "member")
    private List<Borrow> borrows = new ArrayList<>();

    public Member() {
    }

    public Member(String name) {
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

    public List<Borrow> getBorrows() {
        return borrows;
    }

    public void setBorrows(List<Borrow> borrows) {
        this.borrows = borrows;
    }
}
