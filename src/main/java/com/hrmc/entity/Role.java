package com.hrmc.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import com.hrmc.enums.RoleType;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private RoleType roleName;

    @OneToMany(mappedBy = "role")
    private List<User> users;
}