package com.sku.aigongmo.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRepository { }

/**
public interface TestRepository extends JpaRepository<Entity, Long> {
    default Entity getByEntityId(Long id) {
        return findById(id).orElseThrow(EntityNotFoundException::new);
    }
*/
