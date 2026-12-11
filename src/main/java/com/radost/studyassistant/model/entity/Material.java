package com.radost.studyassistant.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "materials",
        uniqueConstraints = @UniqueConstraint(name = "uk_material_user_title", columnNames = {"user_id", "title"}))
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User owner;

    @Column(name = "title")
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    public Material(User owner, String title, String content) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be null.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Content cannot be blank.");
        }
        this.owner = owner;
        this.title = title;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public Long getVersion() {
        return version;
    }

    public User getOwner() {
        return owner;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
