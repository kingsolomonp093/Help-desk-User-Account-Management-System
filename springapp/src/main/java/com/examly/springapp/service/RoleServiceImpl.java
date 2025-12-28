package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo roleRepo;

    public Role createRole(Role role) {
        return roleRepo.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepo.findAll();
    }

    public Role getRoleById(Long id) {
        return roleRepo.findById(id).orElse(null);
    }

    public Role updateRole(Long id, Role role) {
        Role existing = roleRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setRoleName(role.getRoleName());
            return roleRepo.save(existing);
        }
        return null;
    }
}
