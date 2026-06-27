package com.jobportalbackend.springsecurity2.repository;

import com.jobportalbackend.springsecurity2.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<User, Integer> {


    User findByUsername(String username);
}
