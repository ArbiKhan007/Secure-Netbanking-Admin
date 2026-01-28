package com.example.adminservice.repository;

import com.example.adminservice.model.Admin;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepository extends MongoRepository<Admin, String> {
    public Optional<Admin> findAdminByEmail(String email);
}
