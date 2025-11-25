package org.example.entity;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "number")
    private int number;

    @Column(name = "isFree")
    private boolean isFree;

    @OneToMany(
            mappedBy = "room",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private Set<Booking> bookings = new HashSet<Booking>();

    public Room() {
    }

    public Room(
            int number
    ) {
        this.number = number;
        this.isFree = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(
            int number
    ) {
        this.number = number;
    }

    public void freeRoom() {
        this.isFree = true;
    }

    public void closeRoom() {
        this.isFree = false;
    }

    public boolean isFree() {
        return isFree;
    }

    public Set<Booking> getRooms() {
        return bookings;
    }

    public void addRoom(Booking booking) {
        bookings.add(
                booking
        );
    }


}
