package com.agrilink.repository;

import com.agrilink.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {
    List<Resource> findByUserId(UUID userId);
    List<Resource> findByCategoryId(Integer categoryId);
}
