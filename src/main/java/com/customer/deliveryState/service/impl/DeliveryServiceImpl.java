package com.customer.deliveryState.service.impl;

import com.customer.deliveryState.dao.DeliveryEntity;
import com.customer.deliveryState.dao.DeliveryStatusEnum;
import com.customer.deliveryState.exception.DeliveryNotEditableException;
import com.customer.deliveryState.exception.DeliveryNotFoundException;
import com.customer.deliveryState.mapper.DeliveryMapper;
import com.customer.deliveryState.records.DeliveryResponse;
import com.customer.deliveryState.records.UpdateDeliveryRequest;
import com.customer.deliveryState.repository.DeliveryRepository;
import com.customer.deliveryState.service.DeliveryService;
import org.springframework.stereotype.Service;

@Service
public class DeliveryServiceImpl implements DeliveryService {
    private final DeliveryRepository repository;
    private final DeliveryMapper mapper;

    public DeliveryServiceImpl(DeliveryRepository repository,
                               DeliveryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public DeliveryResponse getDelivery(Long id) {

        DeliveryEntity delivery = repository.findById(id)
                .orElseThrow(() -> new DeliveryNotFoundException(id));

        return mapper.toResponse(delivery);
    }

    @Override
    public DeliveryResponse updateDelivery(Long id, UpdateDeliveryRequest request) {

        DeliveryEntity delivery = repository.findById(id)
                .orElseThrow(() -> new DeliveryNotFoundException(id));

        if (delivery.getStatus() == DeliveryStatusEnum.READY) {
            throw new DeliveryNotEditableException(id);
        }

        if (request.address() != null) {
            delivery.setAddress(request.address());
        }

        if (request.deliverySlot() != null) {
            delivery.setDeliverySlot(request.deliverySlot());
        }

        return mapper.toResponse(repository.save(delivery));
    }
}
