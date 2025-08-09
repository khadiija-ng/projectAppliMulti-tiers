package com.uidt.concourService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uidt.concourService.model.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findById(int id);
    Role findByRoleId(int id);
}
