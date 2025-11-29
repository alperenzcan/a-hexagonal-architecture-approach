package com.example.hexa.core.service;

import com.example.hexa.core.domain.BusinessDomain;
import com.example.hexa.core.ports.CachePort;
import com.example.hexa.core.ports.DatabasePort;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@EnableScheduling
public class CacheScheduler {

    private final CachePort cache;
    private final DatabasePort database;

    public CacheScheduler(CachePort cache, DatabasePort database) {
        this.cache = cache;
        this.database = database;
    }

    @Scheduled(fixedRate = 10_000)
    public void saveToDatabase() {
        System.out.println("Saving to db from cache");
        List<BusinessDomain> cached = cache.getAll();
        database.saveAll(cached);
        cache.clear();
    }
}
