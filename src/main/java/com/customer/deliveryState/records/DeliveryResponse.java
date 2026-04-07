package com.customer.deliveryState.records;

import com.customer.deliveryState.dao.DeliveryStatusEnum;

public record DeliveryResponse(Long id,
                               String address,
                               String deliverySlot,
                               DeliveryStatusEnum status) {
}
