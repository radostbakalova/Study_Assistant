package com.radost.studyassistant.model.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

@Entity
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @Column
    private String topic;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "material_id", unique = true)
    private Material material;

    @Column
    private Integer lastScore;

    @Column
    private Integer bestScore;

    @Column
    private int attempts;

    public Progress() {}

    public Progress(Material material) {
        this.material = material;
    }

    public Long getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public Material getMaterial() {
        return material;
    }

    public Integer getLastScore() {
        return lastScore;
    }

    public Integer getBestScore() {
        return bestScore;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    public void setLastScore(Integer lastScore) {
        this.lastScore = lastScore;
    }

    public void setBestScore(Integer bestScore) {
        this.bestScore = bestScore;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public void recordResult(int score) {
        this.lastScore = score;
        this.bestScore = bestScore == null ? score : Math.max(lastScore, bestScore);
        this.attempts++;
    }
}
