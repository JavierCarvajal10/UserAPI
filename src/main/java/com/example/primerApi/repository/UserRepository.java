package com.example.primerApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.primerApi.models.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{

}
