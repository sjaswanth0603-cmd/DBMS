package mth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mth.models.Roles;

public interface RoleRepository extends JpaRepository<Roles, Long> {

}