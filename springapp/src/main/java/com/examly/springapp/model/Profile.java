package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String address;
    private String dob;
    private String gender;

    @ManyToOne(cascade = CascadeType.ALL)
    private UserAccount user;

    public Profile() {}

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getAddress() { return address; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setAddress(String address) { this.address = address; }
    public void setDob(String dob) { this.dob = dob; }
    public void setGender(String gender) { this.gender = gender; }
    public void setUser(UserAccount user) { this.user = user; }
}
