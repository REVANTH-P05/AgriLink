package com.agrilink.repository;

import com.agrilink.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByFarmerId(UUID farmerId);
    List<Product> findByCategoryId(Integer categoryId);
}
