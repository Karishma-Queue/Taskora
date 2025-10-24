package com.karishma.taskora.model.entity;

import com.karishma.taskora.model.enums.RoleType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @Builder.Default
    @Column(nullable=false,unique=true)
    private String userId = UUID.randomUUID().toString();
    private String name;
    @Column(nullable=false,unique=true)
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private RoleType role;
    @Column(nullable =false)
    private String department;
    @Column(nullable=false)
    private String jobTitle;

    private String profile_picture_url;
    private LocalDateTime created_at;


}
