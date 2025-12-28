package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingRepo repo;

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping m) {
        return new ResponseEntity<>(repo.save(m), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> all() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> get(@PathVariable Long id) {
        return ResponseEntity.ok(repo.findById(id).orElse(null));
    }

    @PutMapping(
    value = "/{id}",
    consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.APPLICATION_JSON_VALUE
)
public ResponseEntity<UserRoleMapping> update(
        @PathVariable Long id,
        @RequestBody UserRoleMapping m) {

    UserRoleMapping existing = repo.findById(id).orElse(null);

    if (existing == null) {
        return ResponseEntity.notFound().build();
    }

    existing.setUser(m.getUser());
    existing.setRole(m.getRole());

    UserRoleMapping updated = repo.save(existing);
    return ResponseEntity.ok(updated);
}


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> byUser(@PathVariable Long userId) {
        List<UserRoleMapping> list = repo.findByUserId(userId);
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<List<UserRoleMapping>> byUserRole(
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        return ResponseEntity.ok(repo.findByUserIdAndRoleId(userId, roleId));
    }
}
