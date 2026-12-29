package org.example.repository;

import org.example.entities.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepo extends JpaRepository<Registration,Integer>
{
    boolean existsByEmail(String email);
    boolean existsByEmailAndPassword(String email, String password);
}
