package com.example.KorexFit.tables;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "attendance")
public class Attendance {
//- id (PK)
//- user_id (FK)
//- gym_id (FK)
//- date
//- checkin_time
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;


    @ManyToOne
    @JoinColumn(name = "gym_id", nullable = false)
    private Gyms gym;


    private LocalDate date;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;


    public long getID() {
        return id;
    }

    public Users getUser() {
        return user;
    }

    public Gyms getGym() {
        return gym;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getCheckInTime() {
        return checkInTime;
    }

    public LocalTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setID(long ID) {
        this.id = ID;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public void setGym(Gyms gym) {
        this.gym = gym;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCheckInTime(LocalTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public void setCheckOutTime(LocalTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public Attendance(long ID, Users user, Gyms gym, LocalDate date, LocalTime checkInTime, LocalTime checkOutTime) {
        this.id = ID;
        this.user = user;
        this.gym = gym;
        this.date = date;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    public Attendance() {
    }
}
