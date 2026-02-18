package com.example.quickstartt.user;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    @JsonIgnore // hashli hali de dönmez
    private String passwordHash;

    @Column(nullable = false)
    private String role;

    public AppUser(){

    }

    public AppUser(String email, String passwordHash, String role){
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public Long getId(){
        return id;
    }

    public void setEmail(String email) {this.email = email;}
    public String getEmail(){return email;}


    public void setPasswordHash(String passwordHash){this.passwordHash = passwordHash;}
    public String getPasswordHash(){return passwordHash;}

    public void setRole(String role){this.role = role;}
    public String getRole(){return role;}



}
