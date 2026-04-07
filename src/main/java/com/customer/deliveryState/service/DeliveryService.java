package com.customer.deliveryState.service;

import com.customer.deliveryState.dao.DeliveryEntity;
import com.customer.deliveryState.records.DeliveryResponse;
import com.customer.deliveryState.records.UpdateDeliveryRequest;

public interface DeliveryService {

    DeliveryResponse getDelivery(Long id);

    DeliveryResponse updateDelivery(Long id, UpdateDeliveryRequest request);
}
