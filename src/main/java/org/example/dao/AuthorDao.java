package org.example.dao;


import org.example.config.HibernateUtil;
import org.example.entity.Author;
import org.hibernate.Session;
import org.hibernate.Transaction;


import java.util.List;
import java.util.Optional;


public class AuthorDao {

    public Author save(Author author) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            ///  instead of persist using merge
            ///  persist - when model with no submodels
            session.merge(
                    author
            );

            tx.commit();
            return author;
        } catch (Exception e) {
            System.err.println("Error while saving author: " + e.getMessage());
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public Optional<Author> findById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(
                    s.find(
                            Author.class,
                            id
                    )
            );
        } catch (Exception e) {
            throw e;
        }
    }

    public List<Author> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "from author",
                    Author.class
            ).list();
        } catch (Exception e) {
            throw e;
        }
    }

    public void delete(Author author) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            Author a = s.find(
                    Author.class,
                    author.getId()
            );
            s.remove(
                    a
            );
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e);
        }
    }
}
