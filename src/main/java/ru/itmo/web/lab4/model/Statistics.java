package ru.itmo.web.lab4.model;

import java.time.Instant;

public record Statistics(int total, long hits, long misses, Instant lastClearedAt) {
}
