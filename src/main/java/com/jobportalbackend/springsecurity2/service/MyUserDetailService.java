package com.jobportalbackend.springsecurity2.service;

import com.jobportalbackend.springsecurity2.model.User;
import com.jobportalbackend.springsecurity2.model.UserPrincipal;
import com.jobportalbackend.springsecurity2.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {


    @Autowired
    AdminRepository adminRepo;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = adminRepo.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException(username);
        }

        System.out.println("Password: " + user.getPassword());

        return new UserPrincipal(user);

    }
}
