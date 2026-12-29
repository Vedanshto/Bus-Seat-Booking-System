package org.example.entities;



public class Bus
{
    private int BusId;
    private String BusDriverName;

    public Bus(int busId, String busDriverName) {
        BusId = busId;
        BusDriverName = busDriverName;
    }

    public int getBusId() {
        return BusId;
    }
    public void setBusId(int busId) {}
    public String getBusDriverName() {return  BusDriverName;}
    public void setBusDriverName(String busDriverName) {}

}
