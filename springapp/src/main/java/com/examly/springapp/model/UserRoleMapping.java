package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.persistence.CascadeType;

@Entity
public class UserRoleMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.ALL)
    private UserAccount user;

    @ManyToOne(cascade = CascadeType.ALL)
    private Role role;

    public Long getId() { return id; }
    public UserAccount getUser() { return user; }
    public Role getRole() { return role; }

    public void setUser(UserAccount user) { this.user = user; }
    public void setRole(Role role) { this.role = role; }
}
