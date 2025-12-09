package com.rachellimaa.data_jpa;

import com.rachellimaa.data_jpa.model.UserTest;
import com.rachellimaa.data_jpa.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartApp implements CommandLineRunner {
    @Autowired
    private UserRepository repository;
    @Override
    public void run(String... args) throws Exception {
        UserTest userTest = new UserTest();
        userTest.setName("Rachel");
        userTest.setUsername("rachellimaa");
        userTest.setPassword("Rachel123");

        repository.save(userTest);

        for (UserTest u: repository.findAll()) {
            System.out.println(u);
        }
    }
}
