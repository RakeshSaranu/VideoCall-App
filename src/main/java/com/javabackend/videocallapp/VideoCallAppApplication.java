package com.javabackend.videocallapp;

import com.javabackend.videocallapp.user.User;
import com.javabackend.videocallapp.user.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VideoCallAppApplication {

    public static void main(String[] args) {

        SpringApplication.run(VideoCallAppApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(UserService userService)
    {
        {
            return args -> {

                userService.register(User.builder()
                        .username("Rakesh")
                        .email("rakeshsaranu@gmail.com")
                        .password("R123")
                        .build());


                userService.register(User.builder()
                        .username("Jack")
                        .email("jackchowdhary81@gmail.com")
                        .password("J123")
                        .build());

                userService.register(User.builder()
                        .username("Junnu")
                        .email("junnuchowdhary5@gmail.com")
                        .password("JU123")
                        .build());



            };
        }
    }
//SR123 -RAKESH SARANU PASSWORD

}
