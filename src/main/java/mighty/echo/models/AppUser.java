package mighty.echo.models;


import jakarta.persistence.*;
import lombok.Data;


import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@Table(name = "Users", uniqueConstraints = {@UniqueConstraint(columnNames = "email")})
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 32, updatable = false)
    private String username;

    @Column(nullable = false, length = 128)
    private String displayName;

    @Column(nullable = false, length = 160)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(length = 512)
    private String avatarUrl;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @PrePersist
    public void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public enum Gender {
        MALE, FEMALE, OTHER
    }

}
