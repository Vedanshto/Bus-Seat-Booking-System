package org.example.controllers;

import ch.qos.logback.core.model.*;
import org.example.entities.Bus;
import org.example.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


@RestController
public class MainController {

    @Autowired
    BusService busService;

    @GetMapping("/")
    public List<Bus> index() {
        return busService.getBusList() ;
    }

    @GetMapping("/Bus/{name}")
    public Bus showBus(@PathVariable String name) {
        return busService.GetBusByDriverName(name);
    }

    @PostMapping("/Bus")
    public void postBus(@RequestBody Bus obj)
    {
        busService.addBus(obj);
    }
    @PutMapping("/Bus")
    public void UpdateBus(@RequestBody Bus obj)
    {
        busService.Update(obj);
    }

    @DeleteMapping("/Bus")
    public void Del(@RequestBody Bus obj)
    {
        busService.deleteBus(obj.getBusId());
    }



}
