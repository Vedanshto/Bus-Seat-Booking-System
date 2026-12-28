package org.example.controllers;

import ch.qos.logback.core.model.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class MainController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam String from, @RequestParam String to,Model model) {
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "result";
    }


}
