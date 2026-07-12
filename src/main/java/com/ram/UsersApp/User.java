package com.ram.UsersApp;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.Collections;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity(name="USERS")
public class User {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @NotBlank(message = "Email can not be empty")
    private String email;

    @NotBlank(message = "Name can not be empty")
    private String name;

    private String gravatarUrl;

    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
            message = "Password must be at least 8 characters long and contain at least one number, one uppercase, one lowercase and one special character"
    )
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "USER_ROLES", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    @Singular("role")
    private List<UserRole> userRole;

    private boolean active;

    @PrePersist
    private void prePersist(){
        if(this.gravatarUrl == null){
            this.gravatarUrl = UserGravatar.getGravatarUrlFromEmail(this.email);
        }
        if(this.userRole == null){
            this.userRole = Collections.singletonList(UserRole.INFO);
        }
    }
}

// @PrePersist: This annotation marks the method as a callback for
// the corresponding life cycle event. There are many more of these
// callback annotation markers, such as @PreUpdate, @PreRemove,
// @PostUpddate, @PostRemove, @PostPersist, and @PostLoad.