package com.ram.UsersApp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.data.relational.core.sql.SqlIdentifier;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Arrays;

import static com.ram.UsersApp.UserRole.USER;


@Slf4j
@Configuration
public class UserConfiguration{

    @Component
    class GravatarUrlGeneratingCallback implements BeforeConvertCallback<User> {

        @Override
        public Mono<User> onBeforeConvert(User user, SqlIdentifier sqlIdentifier) {
            if (user.id() == null && (user.gravatarUrl() == null || user.
                    gravatarUrl().isEmpty())) {
                return Mono.just(user.withGravatarUrl(user.email()));
            }
            return Mono.just(user);
        }
    }

    @Bean
    CommandLineRunner init(UserRepository userRepository){
        return args -> {
            userRepository.saveAll(Arrays.asList(
                    new User(null,"ximena@email.com","Ximena",null,"aw2s0me", Arrays.asList(UserRole.USER),true),

                    new User(null,"norma@email.com","Norma" ,null, "aw2s0me", Arrays.asList(USER, UserRole.ADMIN),true))).blockLast(Duration.ofSeconds(10));
        };
    }
}