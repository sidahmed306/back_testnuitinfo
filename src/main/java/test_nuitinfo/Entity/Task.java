package test_nuitinfo.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity                       // Cette classe correspond à une table
@Table(name = "task")         // Nom de la table dans MySQL
public class Task {

    @Id                                                   // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // AUTO_INCREMENT
    private Long id;

    @Column(nullable = false)                 // NOT NULL
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private boolean done = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist                               // Exécuté juste avant l'INSERT
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Task() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}