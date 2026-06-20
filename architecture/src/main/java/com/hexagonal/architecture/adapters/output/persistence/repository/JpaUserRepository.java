package com.hexagonal.architecture.adapters.output.persistence.repository;

import aj.org.objectweb.asm.commons.Remapper;
import com.hexagonal.architecture.adapters.output.persistence.entity.UserEntity;
import com.hexagonal.architecture.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmail(String email);
}
