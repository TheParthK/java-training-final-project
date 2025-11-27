package com.example.OnlineFoodOrderingSystem.entity;

import lombok.*;
import javax.persistence.*;
import javax.validation.constraints.Email;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    @Email
    private String email;

    @Column(nullable=false)
    private String password; // store bcrypt later

    private String name;
    private String phone;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name="user_roles", joinColumns=@JoinColumn(name="user_id"))
    @Column(name="role")
    private Set<String> roles; // e.g. "ROLE_CUSTOMER", "ROLE_ADMIN", "ROLE_AGENT"
}
