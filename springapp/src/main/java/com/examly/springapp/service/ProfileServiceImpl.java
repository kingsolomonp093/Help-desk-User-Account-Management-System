package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo repo;

    public Profile save(Profile p) { return repo.save(p); }
    public List<Profile> getAll() { return repo.findAll(); }
    public Profile getById(Long id) { return repo.findById(id).orElse(null); }
    public List<Profile> getByName(String name) { return repo.findByFirstName(name); }
    public List<Profile> getByNameAndAddress(String n, String a) {
        return repo.findByFirstNameAndAddress(n, a);
    }
}
