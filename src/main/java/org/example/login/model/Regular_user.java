package org.example.login.model;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "regular_user", schema = "all_users")
@PrimaryKeyJoinColumn(name = "user_id")
public class Regular_user extends  User{
}
