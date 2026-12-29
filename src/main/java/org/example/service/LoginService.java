package org.example.service;

import org.example.repository.RegistrationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {


    private final RegistrationRepo registrationRepo;

    public LoginService(RegistrationRepo registrationRepo) {
        this.registrationRepo = registrationRepo;
    }

    public Boolean IsValid(String email,String password)
    {
        return registrationRepo.existsByEmailAndPassword(email,password);
    }

    @Override
    public String toString() {
        return "LoginService{" +
                "registrationRepo=" + registrationRepo +
                '}';
    }
}
