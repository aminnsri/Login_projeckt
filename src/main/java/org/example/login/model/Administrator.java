package org.example.login.model;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Table(name = "administrator", schema = "all_users")
@Entity
@PrimaryKeyJoinColumn(name = "user_id")
public class Administrator extends User {
}
