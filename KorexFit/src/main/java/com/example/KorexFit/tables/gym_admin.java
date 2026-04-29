package com.example.KorexFit.tables;

import jakarta.persistence.*;

@Entity
@Table(name = "gym_admin")
public class gym_admin {
//- id (PK)
//- user_id (FK)
//- gym_id (FK)
//- role (ENUM: OWNER, TRAINER)

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @ManyToOne
    @JoinColumn(name = "gym_id", nullable = false)
    private Gyms gym;

    @Enumerated(EnumType.STRING)
    private Role role;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Users getUserid() {
        return user;
    }

    public void setUserid(Users userid) {
        this.user = userid;
    }

    public Gyms getGymid() {
        return gym;
    }

    public void setGymid(Gyms gymid) {
        this.gym = gymid;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public gym_admin(long id, Users userid, Gyms gymid, Role role) {
        this.id = id;
        this.user = userid;
        this.gym = gymid;
        this.role = role;
    }

    public gym_admin() {
    }
}
enum Role {
    OWNER,
    TRAINER
}