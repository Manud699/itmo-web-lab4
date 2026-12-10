package ru.itmo.web.lab4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.itmo.web.lab4.service.PointService;

@Controller
public class MainController {

    private final PointService service;

    public MainController(PointService pointService){
        this.service = pointService;
    }

    @GetMapping("/")
    public String showMainPage(Model model) {
        model.addAttribute("results", service.getResults());
        model.addAttribute("lastPoint", service.getLastPoint());
        return "main";
    }
}
