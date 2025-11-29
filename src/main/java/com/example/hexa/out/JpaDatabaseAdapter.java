package com.example.hexa.out;

import com.example.hexa.core.domain.BusinessDomain;
import com.example.hexa.core.ports.DatabasePort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Profile("dev")
@Component
public class JpaDatabaseAdapter implements DatabasePort {

    @Override
    public BusinessDomain save() {
        System.out.println("Saving by using jpa");
        return null;
    }

    @Override
    public void saveAll(List<BusinessDomain> list) {
        System.out.println("Saving list by using jpa");
    }

    @Override
    public BusinessDomain get(String id) {
        System.out.println("Getting by using jpa");
        return null;
    }

    @Override
    public List<BusinessDomain> getAll() {
        System.out.println("Getting all by using legacy jpa");
        return null;
    }
}
