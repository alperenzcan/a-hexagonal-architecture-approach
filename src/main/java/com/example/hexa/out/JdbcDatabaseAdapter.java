package com.example.hexa.out;

import com.example.hexa.core.domain.BusinessDomain;
import com.example.hexa.core.ports.DatabasePort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Profile("test")
@Component
public class JdbcDatabaseAdapter implements DatabasePort {

    @Override
    public BusinessDomain save() {
        System.out.println("Saving by using jdbc");
        return null;
    }

    @Override
    public void saveAll(List<BusinessDomain> list) {
        System.out.println("Saving list by using jdbc");
    }

    @Override
    public BusinessDomain get(String id) {
        System.out.println("Getting by using jdbc");
        return null;
    }

    @Override
    public List<BusinessDomain> getAll() {
        System.out.println("Getting all by using legacy jdbc");
        return null;
    }
}
