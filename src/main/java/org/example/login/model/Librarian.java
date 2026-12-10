package org.example.login.model;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
@Entity
@Table(name = "Librarian", schema = "all_users")
@PrimaryKeyJoinColumn(name = "user_id")
public class Librarian extends User {

}

