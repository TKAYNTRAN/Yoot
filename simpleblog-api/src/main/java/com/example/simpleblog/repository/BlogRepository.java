package com.example.simpleblog.repository;

import com.example.simpleblog.domain.Blog;
import com.example.simpleblog.domain.BlogStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BlogRepository extends JpaRepository<Blog, Long> {

    Optional<Blog> findBySlug(String slug);

    Page<Blog> findByAuthorId(Long authorId, Pageable pageable);

    @Query("""
            select distinct b from Blog b
            left join b.tags t
            where b.status = :status
              and (:keyword is null or lower(b.title) like lower(concat('%', :keyword, '%'))
                   or lower(b.summary) like lower(concat('%', :keyword, '%')))
              and (:categoryId is null or b.category.id = :categoryId)
              and (:tagId is null or t.id = :tagId)
            """)
    Page<Blog> search(@Param("status") BlogStatus status,
                      @Param("keyword") String keyword,
                      @Param("categoryId") Long categoryId,
                      @Param("tagId") Long tagId,
                      Pageable pageable);
}
