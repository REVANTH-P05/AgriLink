package com.agrilink.repository;

import com.agrilink.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, UUID> {
    List<Equipment> findByFarmerId(UUID farmerId);
    List<Equipment> findByCategoryId(Integer categoryId);
}
