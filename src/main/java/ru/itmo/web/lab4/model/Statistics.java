package ru.itmo.web.lab4.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;

public record Statistics(int total, long hits, long misses,
                         @JsonFormat(shape = JsonFormat.Shape.STRING) Instant lastClearedAt) {
}
