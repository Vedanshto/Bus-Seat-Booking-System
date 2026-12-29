package org.example.repository;

import org.example.entities.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BusRepo extends JpaRepository<Bus, Integer> {
    Optional<Bus> findFirstByBusDriverName(String busDriverName);
}
