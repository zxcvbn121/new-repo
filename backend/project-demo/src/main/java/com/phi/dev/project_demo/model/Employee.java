package com.phi.dev.project_demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table(name ="employees")
public class Employee {
    @Id
    @GeneratedValue
    private long id;

    @Column(name= "name")
    private String name;
    @Column(name= "email")
    private String email;
    @Column(name= "birth_day")
    private String birthDay;
}
