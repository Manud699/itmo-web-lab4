package ru.itmo.web.lab4.model;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Set;

/**
 * Validates the raw request values:
 * x in [-3; 3], y in {-3, ..., 5}, r in [2; 5].
 */
@Component
public class PointValidator {

    private static final BigDecimal X_MIN = new BigDecimal("-3");
    private static final BigDecimal X_MAX = new BigDecimal("3");
    private static final BigDecimal R_MIN = new BigDecimal("2");
    private static final BigDecimal R_MAX = new BigDecimal("5");
    private static final Set<String> Y_VALUES = Set.of("-3", "-2", "-1", "0", "1", "2", "3", "4", "5");
    private static final int MAX_LENGTH = 50;
    private static final String NUMBER_PATTERN = "-?\\d+(\\.\\d+)?";

    public Point validate(String rawX, String rawY, String rawR) {
        BigDecimal x = parse("x", rawX);
        BigDecimal y = parseY(rawY);
        BigDecimal r = parse("r", rawR);

        checkRange("x", x, X_MIN, X_MAX);
        checkRange("r", r, R_MIN, R_MAX);

        return new Point(x.doubleValue(), y.doubleValue(), r.doubleValue());
    }

    private BigDecimal parse(String name, String raw) {
        if (raw == null || raw.isBlank()) {
            throw new InvalidPointException(name + " is required");
        }
        String value = raw.trim().replace(',', '.');
        if (value.length() > MAX_LENGTH) {
            throw new InvalidPointException(name + " is too long");
        }
        if (!value.matches(NUMBER_PATTERN)) {
            throw new InvalidPointException(name + " must be a number");
        }
        return new BigDecimal(value);
    }

    private BigDecimal parseY(String raw) {
        if (raw == null || !Y_VALUES.contains(raw.trim())) {
            throw new InvalidPointException("y must be one of -3, -2, ..., 5");
        }
        return new BigDecimal(raw.trim());
    }

    private void checkRange(String name, BigDecimal value, BigDecimal min, BigDecimal max) {
        if (value.compareTo(min) < 0 || value.compareTo(max) > 0) {
            throw new InvalidPointException(name + " must be in [" + min + "; " + max + "]");
        }
    }
}
