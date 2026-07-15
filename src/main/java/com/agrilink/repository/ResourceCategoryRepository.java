package com.agrilink.repository;

import com.agrilink.model.ResourceCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceCategoryRepository extends JpaRepository<ResourceCategory, Integer> {
    ResourceCategory findByName(String name);
}
