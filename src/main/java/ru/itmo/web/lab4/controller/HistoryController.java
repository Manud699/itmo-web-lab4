package ru.itmo.web.lab4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import ru.itmo.web.lab4.service.PointService;

@Controller
public class HistoryController {

    private final PointService service;

    public HistoryController(PointService pointService){
        this.service = pointService;
    }

    @DeleteMapping("/points")
    public ResponseEntity<Void>clear(){
        service.clearResults();
        return ResponseEntity.noContent().build();
    }

}
