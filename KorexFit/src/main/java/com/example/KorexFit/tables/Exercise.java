package com.example.KorexFit.tables;

import jakarta.persistence.*;

@Entity
@Table(name = "exercise")
public class Exercise {
//- id (PK)
//- name
//- equipment_id (FK)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "exercise_name" ,nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public Exercise(long id, String name, Equipment equipment) {
        this.id = id;
        this.name = name;
        this.equipment = equipment;
    }

    public Exercise() {
    }
}
