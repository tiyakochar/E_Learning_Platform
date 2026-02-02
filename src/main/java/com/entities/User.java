package com.entities;

import com.controllers.Student;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int u_id;
    @Column(unique = true, nullable = false)
    @NotEmpty(message = "Email shouldn't be null: ")
    private  String email;
    @NotEmpty(message = "pswd shouldn't be empty: ")
    private  String pswd;
    @Pattern(
            regexp = "Admin|Student",
            message="Role must be of Admin or Student"
    )

    private String role;

    public User() {
    }

    public User(int u_id, String email, String pswd, String role) {
        this.u_id = u_id;
        this.email = email;
        this.   pswd = pswd;
        this.role = role;
    }

    public int getU_id() {
        return u_id;
    }

    public void setU_id(int u_id) {
        this.u_id = u_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPswd() {
        return pswd;
    }

    public void setPswd(String pswd) {
        this.pswd = pswd;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
