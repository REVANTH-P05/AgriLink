package com.agrilink.repository;

import com.agrilink.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {
    List<Booking> findByBuyerId(UUID buyerId);
    List<Booking> findByEquipmentId(UUID equipmentId);
}
