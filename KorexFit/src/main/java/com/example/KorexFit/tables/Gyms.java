package com.example.KorexFit.tables;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "gyms")
public class Gyms {
// - id (PK)
//- college_id (FK)
//- name
//- gender_allowed (ENUM: MALE, FEMALE, BOTH)
//- description
//- location
//- created_at

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "college_id")
    private Colleges college;

    @Column(name = "gym_name")
    private String name;

    @Enumerated(EnumType.STRING)
    private AllowedGender gender;

    @Column(name="description")
    private String des;


    private String location;

    private LocalDateTime createdAt;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Colleges getCollege() {
        return college;
    }

    public void setCollege(Colleges college) {
        this.college = college;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AllowedGender getGender() {
        return gender;
    }

    public void setGender(AllowedGender gender) {
        this.gender = gender;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Gyms(long id, Colleges college, String name, AllowedGender gender, String des, String location, LocalDateTime createdAt) {
        this.id = id;
        this.college = college;
        this.name = name;
        this.gender = gender;
        this.des = des;
        this.location = location;
        this.createdAt = createdAt;
    }

    public Gyms() {
    }
}
enum AllowedGender {
    MALE,
    FEMALE,
    BOTH
}