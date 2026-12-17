package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Role;

public interface  RoleRepository extends JpaRepository<Role, String> {
    
}
