package ru.itmo.web.lab4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itmo.web.lab4.service.PointService;

@Controller
public class CheckController {

    private final PointService service;

    public CheckController(PointService pointService){
        this.service = pointService;
    }

    @GetMapping("/check")
    public String check(@RequestParam(required = false, name = "x") String x,
                        @RequestParam(required = false, name = "y") String y,
                        @RequestParam(required = false, name = "r") String r){

        service.check(x,y,r);
        return "redirect:/";
    }

}
