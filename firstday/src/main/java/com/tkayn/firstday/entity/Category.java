package com.tkayn.firstday.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
//@Table(name="Categories")
@Data               //thư viện lombok để tự set - get
@NoArgsConstructor  //quy định không được không có tham số
@AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @Column(columnDefinition = "varchar(200)",nullable = false)
    private String name;
    @Column(columnDefinition = "varchar(200)")
    private String slug;
    @Column(columnDefinition = "text")
    private String description;

    @OneToMany(mappedBy = "category")
    private List<Blog> blogs;
}
