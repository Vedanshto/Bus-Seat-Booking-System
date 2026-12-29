package org.example.service;

import org.example.entities.Bus;
import org.example.repository.BusRepo;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BusService {

    private final BusRepo busRepo;

    public Bus getBusByDriverName(String name) {
        return busRepo.findFirstByBusDriverName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus not found"));
    }


    public BusService(BusRepo busRepo) {
        this.busRepo = busRepo;
    }

    public List<Bus> getBusList() {
        return busRepo.findAll();
    }

    public Bus getBusById(int busId) {
        return busRepo.findById(busId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus not found"));
    }

    public void addBus(Bus bus) {
        busRepo.save( new Bus(bus.getBusDriverName()));  // database assigns the ID
    }

    public void updateBus(Bus bus) {
        getBusById(bus.getBusId());  // 404 if it doesn't exist
        busRepo.save(bus);
    }

    public void deleteBus(int busId) {
        busRepo.deleteById(busId);
    }

    public void Update(Bus obj) {
        busRepo.save(obj);
    }

    @Override
    public String toString() {
        return "BusService{" +
                "busRepo=" + busRepo +
                '}';
    }
}