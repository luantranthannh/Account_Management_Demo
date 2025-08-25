package com.vti.entity;
import javax.persistence.*;

@Entity
@Table(name = "Position")
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Byte id;

    @Column(nullable = false, length = 100)
    private String name;

    public Position() {}

    public Position(Byte id, String name) {
        this.id = id;
        this.name = name;
    }

    // getters & setters
    public Byte getId() { return id; }
    public void setId(Byte id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
