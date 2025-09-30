package org.example.foodieapi.dao;

import org.example.foodieapi.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleDao extends JpaRepository<Role,Integer> {
    Optional<Role> findRoleByRoleName(String roleName);
}
