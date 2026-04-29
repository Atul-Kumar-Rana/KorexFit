package com.example.KorexFit.tables;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "subscription")
public class Subscriptions {
//- id (PK)
//- user_id (FK)
//- gym_id (FK)
//- start_date
//- end_date

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @ManyToOne
    @JoinColumn(name = "gym_id", nullable = false)
    private Gyms gym;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = false)
    private  LocalDate EndDate;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Gyms getGym() {
        return gym;
    }

    public void setGym(Gyms gym) {
        this.gym = gym;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return EndDate;
    }

    public void setEndDate(LocalDate endDate) {
        EndDate = endDate;
    }

    public Subscriptions(long id, Users user, Gyms gym, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.user = user;
        this.gym = gym;
        this.startDate = startDate;
        EndDate = endDate;
    }

    public Subscriptions() {
    }
}

