package com.tkayn.firstday.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryCreateDto {
    private String name;
    private String description;
}