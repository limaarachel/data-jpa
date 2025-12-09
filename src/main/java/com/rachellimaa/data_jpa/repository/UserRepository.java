package com.rachellimaa.data_jpa.repository;

import com.rachellimaa.data_jpa.model.UserTest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserTest, Integer> {

}
