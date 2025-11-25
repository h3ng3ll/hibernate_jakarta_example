package org.example.config;

import org.example.entity.Author;
import org.example.entity.Book;
import org.example.entity.Booking;
import org.example.entity.Room;
import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;


public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration();

            // JDBC настройки
            configuration.setProperty(
                    "hibernate.connection.driver_class",
                    "org.sqlite.JDBC"
            );
            configuration.setProperty(
                    "hibernate.connection.url",
                    "jdbc:sqlite:mydb.db"
            );
            configuration.setProperty(
                    "hibernate.dialect",
                    "org.hibernate.community.dialect.SQLiteDialect"
            );

            // Опции
            configuration.setProperty(
                    "hibernate.show_sql",
                    "true"
            );
            configuration.setProperty(
                    "hibernate.format_sql",
                    "true"
            );
            configuration.setProperty(
                    "hibernate.hbm2ddl.auto",
                    "update"
            );

            // Добавляем аннотированные классы
            configuration.addAnnotatedClass(
                    Author.class
            );
            configuration.addAnnotatedClass(
                    Book.class
            );
            configuration.addAnnotatedClass(
                    Booking.class
            );
            configuration.addAnnotatedClass(
                    Room.class
            );

            StandardServiceRegistryBuilder builder = new StandardServiceRegistryBuilder()
                    .applySettings(
                            configuration.getProperties()
                    );

            return configuration.buildSessionFactory(
                    builder.build()
            );

            //            configuration.configure(
//                    "hibernate.cfg.xml"
//            );
//            StandardServiceRegistryBuilder builder = new StandardServiceRegistryBuilder()
//                    .applySettings(configuration.getProperties());
//
//            return configuration.buildSessionFactory(
//                    builder.build()
//            );
        } catch (HibernateException e) {
            System.err.println("Initial SessionFactory creation failed." + e);
            throw new RuntimeException(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        sessionFactory.close();
    }
}
