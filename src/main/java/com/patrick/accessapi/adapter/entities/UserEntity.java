package com.patrick.accessapi.adapter.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "tb_user")
public class UserEntity {
    @Id
    @GeneratedValue
    private Long id;
    private String email;
    private String password;
    private Boolean admin;
    @OneToOne
    @JoinColumn(name = "people_id")
    private PeopleEntity peopleEntity;
}
