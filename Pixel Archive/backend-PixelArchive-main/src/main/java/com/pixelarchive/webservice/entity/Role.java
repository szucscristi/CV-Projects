package com.pixelarchive.webservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "role")
@Getter
@Setter
public class Role {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // "ROLE_USER" sau "ROLE_ADMIN"
    @Column(unique = true, nullable = false)
    private String name;
}
