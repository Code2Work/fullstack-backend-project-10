package com.code2work.libraryjpa;

import com.code2work.libraryjpa.entity.Book;
import com.code2work.libraryjpa.entity.Borrow;
import com.code2work.libraryjpa.entity.Member;
import com.code2work.libraryjpa.entity.Writer;
import com.code2work.libraryjpa.repository.BookRepository;
import com.code2work.libraryjpa.repository.BorrowRepository;
import com.code2work.libraryjpa.repository.MemberRepository;
import com.code2work.libraryjpa.repository.WriterRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Kütüphane JPA testleri. @DataJpaTest gömülü H2 + EntityManager + transaction sağlar;
 * manuel @Repository bean'leri @Import ile context'e alınır.
 */
@DataJpaTest
@Import({WriterRepository.class, BookRepository.class, MemberRepository.class, BorrowRepository.class})
@DisplayName("Kütüphane JPA testleri")
class LibraryJpaTest {

    @Autowired
    private WriterRepository writerRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private BorrowRepository borrowRepository;

    @Test
    @DisplayName("Book save: id atanır (GeneratedValue)")
    void bookSave_assignsId() {
        Book book = bookRepository.save(new Book("978-1", "Temiz Kod", 2008));
        assertNotNull(book.getId());
    }

    @Test
    @DisplayName("Book findById: kaydedileni getirir")
    void bookFindById() {
        Book saved = bookRepository.save(new Book("978-2", "Refactoring", 1999));
        Book found = bookRepository.findById(saved.getId());
        assertNotNull(found);
        assertEquals("Refactoring", found.getTitle());
    }

    @Test
    @DisplayName("Book findById: olmayan id null döner")
    void bookFindById_missing() {
        assertNull(bookRepository.findById(9999L));
    }

    @Test
    @DisplayName("Book findByIsbn: ISBN ile bulur")
    void bookFindByIsbn() {
        bookRepository.save(new Book("978-3", "Effective Java", 2018));
        Book found = bookRepository.findByIsbn("978-3");
        assertNotNull(found);
        assertEquals("Effective Java", found.getTitle());
    }

    @Test
    @DisplayName("Book findByIsbn: yoksa null")
    void bookFindByIsbn_missing() {
        assertNull(bookRepository.findByIsbn("yok"));
    }

    @Test
    @DisplayName("Book findAll: tüm kitapları getirir")
    void bookFindAll() {
        bookRepository.save(new Book("978-4", "A", 2000));
        bookRepository.save(new Book("978-5", "B", 2001));
        List<Book> all = bookRepository.findAll();
        assertEquals(2, all.size());
    }

    @Test
    @DisplayName("Writer save + findById")
    void writerSaveAndFind() {
        Writer w = writerRepository.save(new Writer("Robert Martin"));
        assertNotNull(w.getId());
        assertEquals("Robert Martin", writerRepository.findById(w.getId()).getName());
    }

    @Test
    @DisplayName("@ManyToMany: kitaba yazar ekle, ilişki kaydedilir")
    void manyToMany_bookWriters() {
        Writer w1 = writerRepository.save(new Writer("Yazar 1"));
        Writer w2 = writerRepository.save(new Writer("Yazar 2"));
        Book book = new Book("978-6", "Ortak Kitap", 2020);
        book.getWriters().add(w1);
        book.getWriters().add(w2);
        bookRepository.save(book);

        Book found = bookRepository.findById(book.getId());
        assertEquals(2, found.getWriters().size());
    }

    @Test
    @DisplayName("findByWriterId: yazarın kitaplarını JOIN ile getirir")
    void findByWriterId() {
        Writer w = writerRepository.save(new Writer("Tek Yazar"));
        Book b1 = new Book("978-7", "Kitap A", 2019);
        b1.getWriters().add(w);
        bookRepository.save(b1);
        Book b2 = new Book("978-8", "Kitap B", 2021);
        b2.getWriters().add(w);
        bookRepository.save(b2);

        List<Book> books = bookRepository.findByWriterId(w.getId());
        assertEquals(2, books.size());
    }

    @Test
    @DisplayName("@OneToMany/@ManyToOne: üye + ödünç kaydı")
    void oneToMany_memberBorrows() {
        Member member = memberRepository.save(new Member("Ali"));
        Book book = bookRepository.save(new Book("978-9", "Ödünç Kitap", 2015));
        borrowRepository.save(new Borrow(member, book, LocalDate.of(2024, 1, 10)));

        List<Borrow> borrows = borrowRepository.findByMemberId(member.getId());
        assertEquals(1, borrows.size());
        assertEquals("Ödünç Kitap", borrows.get(0).getBook().getTitle());
    }

    @Test
    @DisplayName("Borrow @ManyToOne: ödünç → üye ve kitap erişilebilir")
    void borrowRelations() {
        Member member = memberRepository.save(new Member("Ayşe"));
        Book book = bookRepository.save(new Book("978-10", "İlişki Kitabı", 2016));
        Borrow saved = borrowRepository.save(new Borrow(member, book, LocalDate.of(2024, 2, 1)));

        Borrow found = borrowRepository.findById(saved.getId());
        assertEquals("Ayşe", found.getMember().getName());
        assertEquals("İlişki Kitabı", found.getBook().getTitle());
    }

    @Test
    @DisplayName("countByBookId: bir kitabın kaç kez ödünç alındığı (aggregate)")
    void countByBookId() {
        Member m1 = memberRepository.save(new Member("M1"));
        Member m2 = memberRepository.save(new Member("M2"));
        Book book = bookRepository.save(new Book("978-11", "Popüler", 2017));
        borrowRepository.save(new Borrow(m1, book, LocalDate.of(2024, 1, 1)));
        borrowRepository.save(new Borrow(m2, book, LocalDate.of(2024, 1, 2)));

        assertEquals(2, borrowRepository.countByBookId(book.getId()));
    }

    @Test
    @DisplayName("ISBN unique: aynı ISBN ikinci kez kaydedilemez")
    void isbnUnique() {
        bookRepository.save(new Book("978-12", "İlk", 2010));
        assertThrows(Exception.class, () -> {
            bookRepository.save(new Book("978-12", "İkinci", 2011));
            bookRepository.findAll(); // flush'ı tetikler → constraint ihlali
        });
    }
}
