package ru.itmo.web.lab4.model;

import java.time.Instant;

public record Result(Point point, boolean isHit, Instant checkedAt, long executionTimeNanos) {
}
