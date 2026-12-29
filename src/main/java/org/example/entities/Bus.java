package org.example.entities;



public class Bus {
    private int busId;
    private String busDriverName;

    public Bus() { }

    public Bus(int busId, String busDriverName) {
        this.busId = busId;
        this.busDriverName = busDriverName;
    }

    public int getBusId() { return busId; }
    public void setBusId(int busId) { this.busId = busId; }

    public String getBusDriverName() { return busDriverName; }
    public void setBusDriverName(String busDriverName) { this.busDriverName = busDriverName; }
}
