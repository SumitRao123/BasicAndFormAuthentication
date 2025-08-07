package com.example.security.service;

import com.example.security.Entity.UserAuthEntity;
import com.example.security.Repository.UserAuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserAuthService  implements UserDetailsService {

    @Autowired
    UserAuthRepository userAuthRepository;

    public void saveUserAuth(UserAuthEntity userAuthEntity){

        UserAuthEntity userAuthEntity1 =  userAuthRepository.save(userAuthEntity);
        System.out.println(userAuthEntity1);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userAuthRepository.findByusername(username).orElseThrow(()-> new UsernameNotFoundException("User Not found"));
    }
}
