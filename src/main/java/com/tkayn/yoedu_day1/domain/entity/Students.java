package com.tkayn.yoedu_day1.domain.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Students {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String fullName;
    private String email;
    private String phone;
}
