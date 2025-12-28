package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Profile;

public interface ProfileService {
    Profile save(Profile p);
    List<Profile> getAll();
    Profile getById(Long id);
    List<Profile> getByName(String name);
    List<Profile> getByNameAndAddress(String name, String address);
}
