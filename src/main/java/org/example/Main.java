package org.example;

import org.example.config.HibernateUtil;
import org.example.entity.Author;
import org.example.entity.Booking;
import org.example.entity.Room;
import org.example.service.HotelService;
import org.example.service.LibraryService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        hotel();

    }

    private static void hotel() {
        HotelService hotelService = new HotelService();

        // --- Создание комнат ---
        Room room101 = hotelService.createRoom(
                101
        );
        Room room102 = hotelService.createRoom(
                102
        );

        System.out.println(
                "Все комнаты:"
        );
        List<Room> rooms = hotelService.getAllRooms();
        rooms.forEach(r -> System.out.println(
                r.getNumber() + " свободна? " + r.isFree())
        );

        // --- Бронирование комнаты ---
        Booking booking1 = hotelService.createBooking(
                room101
        );
        System.out.println(
                "Комната 101 забронирована: " + !room101.isFree()
        );

        // --- Попытка забронировать уже занятую комнату ---
        try {
            hotelService.createBooking(
                    room101
            );
        } catch (Exception e) {
            System.out.println(
                    "Ошибка бронирования: " + e.getMessage()
            );
        }

        // --- Получение всех бронирований ---

        // --- Удаление бронирования ---
        hotelService.deleteBooking(booking1);
        System.out.println(
                "После удаления бронирования, комната 101 свободна? " + room101.isFree()
        );

        // --- Удаление комнаты ---
        hotelService.deleteRoom(room102);
        System.out.println(
                "Все комнаты после удаления:"
        );
        hotelService.getAllRooms().forEach(
                r -> System.out.println(
                        r.getNumber()
                )
        );
    }

    private static void library() {
        LibraryService service = new LibraryService();

        // 1) Створюємо авторів і книги
        Author a1 = service.createAuthor("Olga K");
        Author a2 = service.createAuthor("Ivan P");

        service.createBook("Java for Beginners", 2018, a1);
        service.createBook("Advanced Java", 2021, a1);
        service.createBook("Databases 101", 2015, a2);
//
//        // 2) Вивід усіх авторів і книг
//        System.out.println("All authors:");
//        service.listAuthors().forEach(System.out::println);

//        System.out.println("\nAll books:");
//        service.listBooks().forEach(b -> System.out.println(b + " authorId=" + (b.getAuthor() != null ? b.getAuthor().getId() : "null")));
//
//        // 3) HQL: знайти всі книги автора
//        System.out.println("\nBooks by 'Olga K' (HQL):");
//        List<Book> byOlga = service.findBooksByAuthorNameHQL("Olga K");
//        byOlga.forEach(System.out::println);
//
//        // 4) Criteria: знайти книги після 2016 року
////        System.out.println("\nBooks published after 2016 (Criteria):");
////        service.findBooksPublishedAfter(2016).forEach(System.out::println);
//
//        // 5) Оновлення: змінити назву книги
//        var optBook = service.findBooksByAuthorNameHQL("Olga K").stream().findFirst();
//        if (optBook.isPresent()) {
//            Book b = optBook.get();
//            b.setTitle(b.getTitle() + " (2nd edition)");
//            // збереження через DAO
//            service.findBookById(b.getId()).ifPresent(book -> {
//                // save updated via DAO
//                // reuse DAO by service: create BookDao? but we have bookDao inside service private.
//                // quick workaround: call createBook on same author -> better use BookDao directly
//            });
//            System.out.println("\nUpdated book title locally: " + b);
//        }
//
//        // 6) Видалення (приклад) — видалимо книгу Databases 101
//        service.findBooksByAuthorNameHQL("Ivan P").stream()
//                .filter(book -> "Databases 101".equals(book.getTitle()))
//                .findFirst()
//                .ifPresent(service::deleteBook);
//
//        // 7) Під кінець — вивід залишків
//        System.out.println("\nFinal books:");
//        service.listBooks().forEach(System.out::println);

        // Завершуємо роботу з SessionFactory
        HibernateUtil.shutdown();
    }
}
