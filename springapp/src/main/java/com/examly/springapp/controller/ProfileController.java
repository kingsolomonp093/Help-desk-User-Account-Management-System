package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService service;

    @PostMapping
    public ResponseEntity<Profile> add(@RequestBody Profile p) {
        return new ResponseEntity<>(service.save(p), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> update(@PathVariable Long id, @RequestBody Profile p) {
        Profile existing = service.getById(id);
        existing.setFirstName(p.getFirstName());
        existing.setAddress(p.getAddress());
        return ResponseEntity.ok(service.save(existing));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Profile>> byName(@PathVariable String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @GetMapping("/search/{name}/{address}")
    public ResponseEntity<List<Profile>> byNameAddress(
            @PathVariable String name,
            @PathVariable String address) {
        return ResponseEntity.ok(service.getByNameAndAddress(name, address));
    }
}
