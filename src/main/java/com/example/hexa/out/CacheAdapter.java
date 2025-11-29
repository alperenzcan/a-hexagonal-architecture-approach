package com.example.hexa.out;

import com.example.hexa.core.domain.BusinessDomain;
import com.example.hexa.core.ports.CachePort;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class CacheAdapter implements CachePort {

    private Map<String, BusinessDomain> cache = new HashMap<>();

    @Override
    public BusinessDomain save() {
        System.out.println("Saving to cache");
        return null;
    }

    @Override
    public void clear() {
        this.cache.clear();
    }

    @Override
    public BusinessDomain get(String id) {
        System.out.println("Getting from cache");
        return null;
    }

    @Override
    public List<BusinessDomain> getAll() {
        return new ArrayList<>(cache.values());
    }
}
