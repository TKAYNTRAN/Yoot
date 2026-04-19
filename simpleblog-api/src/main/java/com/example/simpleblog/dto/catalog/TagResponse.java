package com.example.simpleblog.dto.catalog;

public class TagResponse {

    private final Long id;
    private final String name;
    private final String slug;

    public TagResponse(Long id, String name, String slug) {
        this.id = id;
        this.name = name;
        this.slug = slug;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSlug() { return slug; }
}
