package com.example.KorexFit.tables;

import jakarta.persistence.*;

@Entity
@Table(name = "gym_equipment")
public class Gym_equipment {
//- id (PK)
//- gym_id (FK)
//- equipment_id (FK)
//- quantity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "equipment_id", nullable = false)
    private Equipment equipment;

    @ManyToOne
    @JoinColumn(name = "gym_id", nullable = false)
    private Gyms gym;

    private int quantity;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public Gyms getGym() {
        return gym;
    }

    public void setGym(Gyms gym) {
        this.gym = gym;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Gym_equipment(long id, Equipment equipment, Gyms gym, int quantity) {
        this.id = id;
        this.equipment = equipment;
        this.gym = gym;
        this.quantity = quantity;
    }

    public Gym_equipment() {
    }
}
