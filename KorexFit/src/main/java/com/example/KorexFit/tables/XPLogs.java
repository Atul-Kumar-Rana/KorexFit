package com.example.KorexFit.tables;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "xp_logs")
public class XPLogs {
//- id (PK)
//- user_id (FK)
//- gym_id (FK)
//- source (ENUM: WORKOUT, ATTENDANCE, REVIEW, PENALTY)
//- source_id
//- xp_earned   -- can be negative
//- created_at

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gym_id", nullable = false)
    private Gyms gym;

    @Enumerated(EnumType.STRING)
    private Source source;
    private int xpEarned;

    private LocalDateTime createdAt;

    public XPLogs() {}

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Source getSource() {
        return source;
    }

    public void setSource(Source source) {
        this.source = source;
    }

    public int getXpEarned() {
        return xpEarned;
    }

    public void setXpEarned(int xpEarned) {
        this.xpEarned = xpEarned;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public XPLogs(Long id, Users user, Gyms gym, Source source, int xpEarned, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.gym = gym;
        this.source = source;
        this.xpEarned = xpEarned;
        this.createdAt = createdAt;
    }
}

enum Source {
    WORKOUT,
    ATTENDANCE,
    REVIEW,
    PENALTY
}
