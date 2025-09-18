package com.music.musify.service;

import com.music.musify.document.User;
import com.music.musify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class DataInitializationService implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run (String ...args) throws  Exception{
        createDefaultAdminUser();
    }

    private void createDefaultAdminUser(){
        if(!userRepository.existsByEmail("admin@musify.com")){
            User adminUser = User.builder()
                    .email("admin@musify.com")
                    .password("admin2004")
                    .role(User.Role.ADNIN)
                    .build();

         userRepository.save(adminUser);
         log.info("admin created");
        }else {
            log.info("admin exists");
        }
    }
}
