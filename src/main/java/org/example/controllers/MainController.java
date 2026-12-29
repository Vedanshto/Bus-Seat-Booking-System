package org.example.controllers;

import org.example.entities.Registration;
import org.example.service.LoginService;
import org.example.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

    @Controller
    public class MainController {

        private final RegistrationService registrationService;
        private final LoginService loginService;

        public MainController(RegistrationService registrationService ,  LoginService loginService1) {
            this.registrationService = registrationService;
            this.loginService = loginService1;
        }

        @GetMapping("/")
        public String index() {
            return "RegisterPage";
        }




        @PostMapping("/login")
        public String login(@RequestParam String email,
                            @RequestParam String password) {

            boolean valid = loginService.IsValid(email, password);

            System.out.println("Email: " + email);
            System.out.println("Login valid: " + valid);

            if (valid) {
                return "redirect:/home";
            }

            return "UserNotFound";
        }


        @RequestMapping("/login")
        public String login() {
            return "Login";
        }

        @PostMapping("/register")
        public String register(
                @RequestParam String name,
                @RequestParam String email,
                @RequestParam String phone,
                @RequestParam String password) {

            System.out.println("REGISTER METHOD HIT");

            if (registrationService.existsByEmail(email)) {
                System.out.println("EMAIL ALREADY EXISTS");
                return "redirect:/?error=emailExists";
            }

            Registration registration = new Registration();
            registration.setName(name);
            registration.setEmail(email);
            registration.setPhone(phone);
            registration.setPassword(password);

            registrationService.save(registration);

            System.out.println("REGISTRATION SUCCESSFUL");

            return "redirect:/login";
        }








    }




