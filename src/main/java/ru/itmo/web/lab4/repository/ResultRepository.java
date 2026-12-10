package ru.itmo.web.lab4.repository;

import org.springframework.stereotype.Repository;
import ru.itmo.web.lab4.model.Result;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Keeps every checked point of the application in memory.
 */
@Repository
public class ResultRepository {

    private final List<Result> resultList = new CopyOnWriteArrayList<>();
    private volatile Instant lastClearedAt;

    public void add(Result result){
        resultList.add(result);
    }

    public List<Result> findAll() {
        return List.copyOf(resultList);
    }

    public void clear(){
        resultList.clear();
        lastClearedAt = Instant.now();
    }

    public Instant getLastClearedAt(){
        return  lastClearedAt;
    }
}
