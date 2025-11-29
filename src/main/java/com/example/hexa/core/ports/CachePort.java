package com.example.hexa.core.ports;

import com.example.hexa.core.domain.BusinessDomain;

import java.util.List;

public interface CachePort {

    BusinessDomain save();

    void clear();

    BusinessDomain get(String id);

    List<BusinessDomain> getAll();
}
