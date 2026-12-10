package ru.itmo.web.lab4.service;

import org.springframework.stereotype.Service;
import ru.itmo.web.lab4.model.AreaChecker;
import ru.itmo.web.lab4.model.Point;
import ru.itmo.web.lab4.model.PointValidator;
import ru.itmo.web.lab4.model.Result;
import ru.itmo.web.lab4.model.Statistics;
import ru.itmo.web.lab4.repository.ResultRepository;

import java.time.Instant;
import java.util.List;

/**
 * Business logic: checks points, keeps the history and computes the statistics.
 */
@Service
public class PointService {

    private final PointValidator validator;
    private final AreaChecker areaChecker;
    private final ResultRepository repository;
    private final StatsSubscriptions subscriptions;

    public PointService(PointValidator validator, AreaChecker areaChecker, ResultRepository repository,
                        StatsSubscriptions subscriptions) {
        this.validator = validator;
        this.areaChecker = areaChecker;
        this.repository = repository;
        this.subscriptions = subscriptions;
    }

    public Result check(String rawX, String rawY, String rawR) {
        long start = System.nanoTime();
        Point point = validator.validate(rawX, rawY, rawR);
        boolean hit = areaChecker.isHit(point);
        Result result = new Result(point, hit, Instant.now(), System.nanoTime() - start);
        repository.add(result);
        subscriptions.publish(getStatistics());
        return result;
    }

    public List<Result> getResults() {
        return repository.findAll();
    }

    public void clearResults() {
        repository.clear();
        subscriptions.publish(getStatistics());
    }

    public Statistics getStatistics() {
        List<Result> results = repository.findAll();
        long hits = results.stream().filter(Result::isHit).count();
        return new Statistics(results.size(), hits, results.size() - hits, repository.getLastClearedAt());
    }

    public Point getLastPoint() {
        List<Result> results = repository.findAll();
        return results.isEmpty() ? null : results.get(results.size() - 1).point();
    }

}
