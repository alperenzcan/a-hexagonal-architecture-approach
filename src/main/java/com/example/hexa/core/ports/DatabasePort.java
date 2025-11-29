package com.example.hexa.core.ports;

import com.example.hexa.core.domain.BusinessDomain;

import java.util.List;

public interface DatabasePort {

    BusinessDomain save();

    void saveAll(List<BusinessDomain> list);

    BusinessDomain get(String id);

    List<BusinessDomain> getAll();
}
