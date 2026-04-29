package com.example.KorexFit.tables;

import jakarta.persistence.*;

@Entity
@Table(name = "equipment")
public class Equipment {
//- id (PK)
//- name
//- category (ENUM: CARDIO, STRENGTH, MACHINE)

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "equipment_name" ,nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private Category category;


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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Equipment(long id, String name, Category category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    public Equipment() {
    }
}
enum Category{
    CARDIO,
    STRENGTH,
    MACHINE,
    OTHERS
}
