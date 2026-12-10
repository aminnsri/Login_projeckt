package org.example.login.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@Table(name="users",schema = "all_users")
@Inheritance(strategy = InheritanceType.JOINED)
 public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long  id;

    @Column(name = "username", nullable = false, unique = true)
    String name;

    @Column(name="password",nullable = false)
    String password;

    @CreationTimestamp
    @Column(name = "creation_date",updatable = false)
    private LocalDateTime CreationDate;

    @UpdateTimestamp
    @Column(name="last_update_date")
    private LocalDateTime LastUpdateDate;

}
