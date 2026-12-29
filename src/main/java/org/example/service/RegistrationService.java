package org.example.service;
import org.hibernate.internal.build.AllowNonPortable;
import org.example.entities.Registration;
import org.example.repository.RegistrationRepo;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final RegistrationRepo registrationRepo;

    public RegistrationService(RegistrationRepo registrationRepo) {
        this.registrationRepo = registrationRepo;
    }

    public void save(Registration registration) {
        registrationRepo.save(registration);
    }

    public boolean existsByEmail(String email) {
        return registrationRepo.existsByEmail(email);
    }

    @Override
    public String toString() {
        return "RegistrationService{" +
                "registrationRepo=" + registrationRepo +
                '}';
    }
}