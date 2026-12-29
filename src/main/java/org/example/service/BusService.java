package org.example.service;

import org.example.entities.Bus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class BusService {



    List<Bus>busList = new ArrayList<>(List.of(new Bus(101,"raju") , new Bus(103,"sanju") ));

    public List<Bus> getBusList()
    {
        return busList;
    }

    public  Bus GetBusByDriverName(String driverName)
    {
        for(Bus bus:busList )
        {
            if(Objects.equals(bus.getBusDriverName(), driverName))
            {
                return bus;
            }
        }
        throw new RuntimeException();
    }

    public void addBus(Bus bus)
    {
        busList.add(bus);
    }

    @Override
    public String toString() {
        return "BusService{" +
                "busList=" + busList +
                '}';
    }

    public void Update(Bus obj) {
        for(Bus bus:busList )
        {
            if (bus.getBusId() == obj.getBusId()) {
                bus.setBusDriverName(obj.getBusDriverName());
                return;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus not found");
    }
    public void deleteBus(int busId) {
        boolean removed = busList.removeIf(bus -> bus.getBusId() == busId);
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus not found");
        }
    }
}
