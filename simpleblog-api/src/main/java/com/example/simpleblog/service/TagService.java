package com.example.simpleblog.service;

import com.example.simpleblog.domain.Tag;
import com.example.simpleblog.dto.catalog.TagRequest;
import com.example.simpleblog.dto.catalog.TagResponse;
import com.example.simpleblog.exception.BadRequestException;
import com.example.simpleblog.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;
    private final SlugService slugService;

    public TagService(TagRepository tagRepository, SlugService slugService) {
        this.tagRepository = tagRepository;
        this.slugService = slugService;
    }

    public List<TagResponse> getAll() {
        return tagRepository.findAll().stream()
                .map(tag -> new TagResponse(tag.getId(), tag.getName(), tag.getSlug()))
                .toList();
    }

    public TagResponse create(TagRequest request) {
        if (tagRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("Tag đã tồn tại");
        }
        Tag tag = new Tag();
        tag.setName(request.getName());
        tag.setSlug(slugService.toSlug(request.getName()));
        Tag saved = tagRepository.save(tag);
        return new TagResponse(saved.getId(), saved.getName(), saved.getSlug());
    }
}
