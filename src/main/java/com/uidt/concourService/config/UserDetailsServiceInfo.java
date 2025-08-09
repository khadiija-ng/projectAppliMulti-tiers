package com.uidt.concourService.config;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.uidt.concourService.model.UserInfo;
import com.uidt.concourService.repository.UserInfoRepository;

public class UserDetailsServiceInfo implements UserDetailsService{
 @Autowired
    private UserInfoRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserInfo> credential = repository.findByEmail(username);
        return credential.map(UserDetailsInfo::new).orElseThrow(() -> new UsernameNotFoundException("user not found with email :" + username));
    }
}
