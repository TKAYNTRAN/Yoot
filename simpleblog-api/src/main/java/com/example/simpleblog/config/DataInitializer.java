package com.example.simpleblog.config;

import com.example.simpleblog.domain.Blog;
import com.example.simpleblog.domain.BlogStatus;
import com.example.simpleblog.domain.Category;
import com.example.simpleblog.domain.Role;
import com.example.simpleblog.domain.RoleName;
import com.example.simpleblog.domain.Tag;
import com.example.simpleblog.domain.AppUser;
import com.example.simpleblog.repository.BlogRepository;
import com.example.simpleblog.repository.CategoryRepository;
import com.example.simpleblog.repository.RoleRepository;
import com.example.simpleblog.repository.TagRepository;
import com.example.simpleblog.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(RoleRepository roleRepository,
                               UserRepository userRepository,
                               CategoryRepository categoryRepository,
                               TagRepository tagRepository,
                               BlogRepository blogRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                    .orElseGet(() -> roleRepository.save(new Role(RoleName.ADMIN)));
            Role userRole = roleRepository.findByName(RoleName.USER)
                    .orElseGet(() -> roleRepository.save(new Role(RoleName.USER)));

            AppUser admin = userRepository.findByUsername("admin")
                    .orElseGet(() -> {
                        AppUser user = new AppUser();
                        user.setUsername("admin");
                        user.setEmail("admin@demo.local");
                        user.setFullName("System Admin");
                        user.setPassword(passwordEncoder.encode("123456"));
                        user.setRole(adminRole);
                        return userRepository.save(user);
                    });

            AppUser writer = userRepository.findByUsername("user1")
                    .orElseGet(() -> {
                        AppUser user = new AppUser();
                        user.setUsername("user1");
                        user.setEmail("user1@demo.local");
                        user.setFullName("Demo User");
                        user.setPassword(passwordEncoder.encode("123456"));
                        user.setRole(userRole);
                        return userRepository.save(user);
                    });

            Category java = categoryRepository.findBySlug("java")
                    .orElseGet(() -> categoryRepository.save(new Category("Java", "java", "Bài viết về Java")));
            Category backend = categoryRepository.findBySlug("backend")
                    .orElseGet(() -> categoryRepository.save(new Category("Backend", "backend", "Bài viết về backend")));

            Tag springBoot = tagRepository.findBySlug("spring-boot")
                    .orElseGet(() -> tagRepository.save(new Tag("Spring Boot", "spring-boot")));
            Tag jpa = tagRepository.findBySlug("jpa")
                    .orElseGet(() -> tagRepository.save(new Tag("JPA", "jpa")));
            Tag security = tagRepository.findBySlug("spring-security")
                    .orElseGet(() -> tagRepository.save(new Tag("Spring Security", "spring-security")));

            if (blogRepository.count() == 0) {
                Blog blog1 = new Blog();
                blog1.setTitle("Spring Boot cho người mới bắt đầu");
                blog1.setSlug("spring-boot-cho-nguoi-moi-bat-dau");
                blog1.setSummary("Giới thiệu nhanh về Spring Boot và lý do nên dùng.");
                blog1.setContent("Nội dung demo cho bài viết Spring Boot.");
                blog1.setStatus(BlogStatus.PUBLISHED);
                blog1.setAuthor(admin);
                blog1.setCategory(java);
                blog1.setTags(Set.of(springBoot, jpa));
                blogRepository.save(blog1);

                Blog blog2 = new Blog();
                blog2.setTitle("JWT Security cơ bản cho REST API");
                blog2.setSlug("jwt-security-co-ban-cho-rest-api");
                blog2.setSummary("Demo xác thực JWT với Spring Security.");
                blog2.setContent("Nội dung demo cho JWT Security.");
                blog2.setStatus(BlogStatus.DRAFT);
                blog2.setAuthor(writer);
                blog2.setCategory(backend);
                blog2.setTags(Set.of(security));
                blogRepository.save(blog2);
            }
        };
    }
}
