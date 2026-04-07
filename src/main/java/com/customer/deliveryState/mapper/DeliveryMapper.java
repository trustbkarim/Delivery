package com.customer.deliveryState.mapper;

import com.customer.deliveryState.dao.DeliveryEntity;
import com.customer.deliveryState.records.DeliveryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {

    DeliveryResponse toResponse(DeliveryEntity delivery);
}
