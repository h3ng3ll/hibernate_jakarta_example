package org.example.service;

import org.example.dao.BookingDao;
import org.example.dao.RoomDao;
import org.example.entity.Booking;
import org.example.entity.Room;

import java.util.List;
import java.util.Optional;

public class HotelService {

    private BookingDao bookingDao = new BookingDao();
    private RoomDao roomDao = new RoomDao();

    public HotelService() {}

    // --- ROOM CRUD ---

    public Room createRoom(int number) {
        Room room = new Room(number);
        return roomDao.save(room);
    }

    public Optional<Room> getRoom(Long id) {
        return roomDao.findById(id);
    }

    public List<Room> getAllRooms() {
        return roomDao.findAll();
    }

    public Room updateRoom(Room room) {
        return roomDao.save(room);
    }

    public void deleteRoom(Room room) {
        roomDao.delete(room);
    }

    // --- BOOKING CRUD ---

    public Booking createBooking(Room room) {

        roomDao.findById(room.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Room not found"
                        )
                );

        if (!room.isFree()) {
            throw new IllegalStateException("Room is already booked");
        }
        Booking booking = new Booking(room);
        room.closeRoom();
        roomDao.save(room);
        return bookingDao.save(booking);
    }

    public Optional<Booking> getBooking(Long id) {
        return bookingDao.findById(id);
    }

    public List<Booking> getAllBookings() {
        return bookingDao.findAll();
    }

    public void deleteBooking(Booking booking) {
        Room room = booking.getRoom();
        room.freeRoom();
        roomDao.save(room);
        bookingDao.delete(booking);
    }
}
