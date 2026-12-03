package ru.itmo.web.lab4.model;

import org.springframework.stereotype.Component;

/**
 * Quarter circle in quadrant II, rectangle in quadrant I, triangle in quadrant IV.
 */
@Component
public class AreaChecker {

    public boolean isHit(Point point) {
        return isInQuarterCircle(point) || isInRectangle(point) || isInTriangle(point);
    }

    private boolean isInQuarterCircle(Point point) {
        double x = point.x();
        double y = point.y();
        double r = point.r();
        return x <= 0 && y >= 0 && x * x + y * y <= r * r;
    }

    private boolean isInRectangle(Point point) {
        double x = point.x();
        double y = point.y();
        double r = point.r();
        return x >= 0 && y >= 0 && x <= r / 2 && y <= r;
    }

    private boolean isInTriangle(Point point) {
        double x = point.x();
        double y = point.y();
        double r = point.r();
        return x >= 0 && y <= 0 && y >= x - r / 2;
    }
}
