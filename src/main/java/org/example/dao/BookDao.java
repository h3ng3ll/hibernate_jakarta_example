package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.Book;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class BookDao {

    public Book save(Book book) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.persist(
                    book
            );
            tx.commit();
            return book;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public Optional<Book> findById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(
                    s.find(
                            Book.class,
                            id
                    )
            );
        }
    }

    public List<Book> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "from books ",
                    Book.class
            ).list();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(Book book) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            Book b = s.find(
                    Book.class,
                    book.getId()
            );
            s.remove(
                    b
            );
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e);
        }
    }
}
