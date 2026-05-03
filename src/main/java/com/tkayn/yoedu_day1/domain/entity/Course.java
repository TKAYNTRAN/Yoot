package com.tkayn.yoedu_day1.domain.entity;

import com.tkayn.yoedu_day1.domain.AuditableEntity;
import com.tkayn.yoedu_day1.domain.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Course extends AuditableEntity {

    @Column(columnDefinition = "varchar(20)")
    private String courseCode;

    @Column(columnDefinition = "varchar(100)")
    private String name;

    @Column(columnDefinition = "text",nullable = true)
    private String description;

    @Column(name = "Phi")
    private double fee;

    private int totalSessions;

    private byte isActive;
}
