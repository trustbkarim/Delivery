package com.customer.deliveryState.controller;

import com.customer.deliveryState.records.DeliveryResponse;
import com.customer.deliveryState.records.UpdateDeliveryRequest;
import com.customer.deliveryState.service.DeliveryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public DeliveryResponse get(@PathVariable Long id) {
        return service.getDelivery(id);
    }

    @PutMapping("/{id}")
    public DeliveryResponse update(
            @PathVariable Long id,
            @RequestBody UpdateDeliveryRequest request) {

        return service.updateDelivery(id, request);
    }
}
