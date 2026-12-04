package ru.itmo.web.lab4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.itmo.web.lab4.service.PointService;

@Controller
public class StatsController {

    private final PointService service;

    public StatsController(PointService pointService){
        this.service = pointService;
    }

    @GetMapping("/stats")
    public String showStats(Model model) {
        model.addAttribute("stats", service.getStatistics());
        return "stats";
    }
}
