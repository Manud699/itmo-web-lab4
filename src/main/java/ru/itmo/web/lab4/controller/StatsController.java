package ru.itmo.web.lab4.controller;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import ru.itmo.web.lab4.service.PointService;
import ru.itmo.web.lab4.service.StatsSubscriptions;

@Controller
public class StatsController {

    private final PointService service;
    private final StatsSubscriptions subscriptions;

    public StatsController(PointService pointService, StatsSubscriptions subscriptions){
        this.service = pointService;
        this.subscriptions = subscriptions;
    }

    @GetMapping("/stats")
    public String showStats(Model model) {
        model.addAttribute("stats", service.getStatistics());
        return "stats";
    }

    @GetMapping(path = "/stats/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @ResponseBody
    public SseEmitter streamStats() {
        return subscriptions.subscribe(service.getStatistics());
    }
}
