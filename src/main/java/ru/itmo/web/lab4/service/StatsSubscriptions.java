package ru.itmo.web.lab4.service;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import ru.itmo.web.lab4.model.Statistics;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Keeps the open statistics subscriptions and pushes new statistics to all of them.
 */
@Component
public class StatsSubscriptions {

    private static final long TIMEOUT_MILLIS = 30 * 60 * 1000L;

    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SseEmitter subscribe(Statistics current) {
        SseEmitter emitter = new SseEmitter(TIMEOUT_MILLIS);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(emitter::complete);
        emitter.onError(error -> emitters.remove(emitter));
        emitters.add(emitter);
        send(emitter, current);
        return emitter;
    }

    public void publish(Statistics statistics) {
        emitters.forEach(emitter -> send(emitter, statistics));
    }

    private void send(SseEmitter emitter, Statistics statistics) {
        try {
            emitter.send(SseEmitter.event().name("stats").data(statistics));
        } catch (IOException | IllegalStateException e) {
            emitters.remove(emitter);
        }
    }
}
