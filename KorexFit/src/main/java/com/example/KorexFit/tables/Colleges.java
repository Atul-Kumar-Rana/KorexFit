package com.example.KorexFit.tables;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "college")
public class Colleges {
//- id (PK)
//- name
//- city
//- created_at
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name="college_name")
    private String collegeName;

    @Column(name = "city")
    private String city;

    private LocalDate createdAt;


    public long getID() {
        return id;
    }

    public void setID(long ID) {
        this.id = ID;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public Colleges(long ID, String collegeName, String city, LocalDate createdAt) {
        this.id = ID;
        this.collegeName = collegeName;
        this.city = city;
        this.createdAt = createdAt;
    }

    public Colleges() {
    }
}
