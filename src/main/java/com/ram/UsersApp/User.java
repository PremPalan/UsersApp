package com.ram.UsersApp;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Collection;
import java.util.UUID;

@Table("PEOPLE")
public record User (

        @Id
        UUID id,

        @NotBlank(message = "Email can not be empty")
        String email,

        @NotBlank(message = "Name can not be empty")
        String name,

        String gravatarUrl,

        @Pattern(
                regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
                message = "Password must be at least 8 characters long and contain at least one number, one uppercase, one lowercase and one special character"
        )
        String password,

        Collection<UserRole> userRole,

        boolean active
){
    public User withGravatarUrl(String email) {
        String url = UserGravatar.getGravatarUrlFromEmail(email);
        return new User(UUID.randomUUID(), email, name, url, password,
                userRole, active);
    }
}