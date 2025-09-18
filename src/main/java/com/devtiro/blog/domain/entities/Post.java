package com.devtiro.blog.domain.entities;

import com.devtiro.blog.domain.PostStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "posts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // post id

    @Column(nullable = false)
    private String title; // post title

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content; // content of post -> columnDefinition = TEXT means we can accomodate for varies length text . 

    @Column(nullable = false)
    @Enumerated(EnumType.STRING) // to specify enum type as string . 
    private PostStatus status; // current status of post -> PostStatus Enum class . 

    @Column(nullable = false)
    private Integer readingTime; // reading time in mins before we save post

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Post post = (Post) o;
        return Objects.equals(id, post.id) && Objects.equals(title, post.title) && Objects.equals(content, post.content) && status == post.status && Objects.equals(readingTime, post.readingTime) && Objects.equals(createdAt, post.createdAt) && Objects.equals(updatedAt, post.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, content, status, readingTime, createdAt, updatedAt);
    }

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // user - post relationship in database

    @ManyToOne(fetch = FetchType.LAZY) // Many post can have single user . 
    @JoinColumn(name = "author_id", nullable = false) // fetch data from user table column name = "author_id" . 
    private User author; // User who created post

    // category - post relationship in database

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false) // fetch data from category table using its column :- "category_id" . 
    private Category category; // Ctaegory under which post lies

    @ManyToMany
    @JoinTable(
            name = "post_tags",
            joinColumns = @JoinColumn(name="post_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    ) // name :- the name of the final jooined table
    private Set<Tag> tags = new HashSet<>();


}
