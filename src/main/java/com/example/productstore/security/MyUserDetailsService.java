package com.example.productstore.security;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import  java.util.Optional;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user=userRepository.findByUserName(username);
        if(user.isEmpty())
            throw new UsernameNotFoundException("Not found : "+username);
        return new MyUserDetails(user.get());
    }
}
