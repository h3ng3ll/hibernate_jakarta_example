package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.Booking;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class BookingDao {

    public Booking save(Booking booking) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();

            s.persist(
                    booking
            );
            tx.commit();
            return booking;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    public List<Booking> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "from Booking",
                    Booking.class
            ).list();
        } catch (Exception e) {
            throw e;
        }
    }

    public Optional<Booking> findById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return Optional.ofNullable(
                    s.find(
                            Booking.class ,
                            id
                    )
            );
        }
    }
    public void delete(Booking booking) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.remove(
                    booking
            );
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }
}
