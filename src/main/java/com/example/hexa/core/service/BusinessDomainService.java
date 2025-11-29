package com.example.hexa.core.service;

import com.example.hexa.core.domain.BusinessDomain;
import com.example.hexa.core.ports.CachePort;
import com.example.hexa.core.ports.DatabasePort;
import org.springframework.stereotype.Service;

@Service
public class BusinessDomainService {

    private final CachePort cache;
    private final DatabasePort database;

    public BusinessDomainService(CachePort cache, DatabasePort database) {
        this.cache = cache;
        this.database = database;
    }

    public void save() {
        cache.save();
    }

    public BusinessDomain get(String id) {
        BusinessDomain cached = cache.get(id);
        if(cached != null) {
            return cached;
        }
        BusinessDomain domain = database.get(id);
        return domain;
    }
}
