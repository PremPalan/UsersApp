package com.ram.UsersApp;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@AllArgsConstructor
@Configuration
public class UsersRoutes {

    private final UserRepository userRepository;

    // 1. GET /users - Returns all users
    @Bean
    public RouterFunction<ServerResponse> getUsersRoute() {
        return route(GET("/users"), request ->
                ServerResponse.ok()
                        .body(this.userRepository.findAll(), User.class)
        );
    }

    // 2. POST /users - Saves and returns the created user
    @Bean
    public RouterFunction<ServerResponse> postUserRoute() {
        return route(POST("/users"), request ->
                request.bodyToMono(User.class)
                        .flatMap(this.userRepository::save)
                        .flatMap(savedUser -> ServerResponse.ok().bodyValue(savedUser))
        );
    }

    // 3. GET /users/{email} - Finds a user by email
    @Bean
    public RouterFunction<ServerResponse> findUserByEmail() {
        return route(GET("/users/{email}"), request ->
                ServerResponse.ok()
                        .body(this.userRepository.findByEmail(request.pathVariable("email")), User.class)
        );
    }

    // 4. DELETE /users/{email} - Deletes a user by email
    @Bean
    public RouterFunction<ServerResponse> deleteUserByEmail() {
        return route(DELETE("/users/{email}"), request ->
                this.userRepository.deleteByEmail(request.pathVariable("email"))
                        .then(ServerResponse.noContent().build())
        );
    }
}