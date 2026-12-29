package org.example.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int busId;

    private String busDriverName;

    public Bus() { }

    public Bus(String busDriverName) {
        this.busDriverName = busDriverName;
    }

    public int getBusId() { return busId; }
    public void setBusId(int busId) { this.busId = busId; }

    public String getBusDriverName() { return busDriverName; }
    public void setBusDriverName(String busDriverName) { this.busDriverName = busDriverName; }
}
