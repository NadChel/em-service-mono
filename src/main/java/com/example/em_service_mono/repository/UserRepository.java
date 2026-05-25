package com.example.em_service_mono.repository;

import com.example.em_service_mono.data.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.RepositoryDefinition;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RepositoryDefinition(idClass = UUID.class, domainClass = User.class)
public interface UserRepository {

    List<User> findAll(Pageable pageable);

    Optional<User> findById(UUID id);

    Optional<User> findByName(String name);

    boolean existsByName(String name);

    void deleteById(UUID id);

    User save(User user);
}
