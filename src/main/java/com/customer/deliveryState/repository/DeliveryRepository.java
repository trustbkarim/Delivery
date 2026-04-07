package com.customer.deliveryState.repository;

import com.customer.deliveryState.dao.DeliveryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository extends JpaRepository<DeliveryEntity, Long> {
}
