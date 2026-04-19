package com.tkayn.yoedu_day1.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@MappedSuperclass
public class AuditableEntity extends  BaseEntity
{
    @CreationTimestamp
    @Column(name ="create_at",nullable = false,updatable = false)
    private LocalDateTime createAt;

    @UpdateTimestamp
    @Column(name ="update_at",nullable = false)
    private LocalDateTime updateAt;

}
