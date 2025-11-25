package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.Room;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class RoomDao {

    public Room save(Room room) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            room = s.merge(
                    room
            );
            tx.commit();
            return room;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    public Optional<Room> findById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(
                    s.find(
                            Room.class,
                            id
                    )
            );
        } catch (Exception e) {
            throw e;
        }
    }

    public List<Room> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "from Room",
                    Room.class
            ).list();
        } catch (Exception e) {
            throw e;
        }
    }

    public void delete(Room room) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.remove(
                    room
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
