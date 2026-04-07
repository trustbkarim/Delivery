package com.customer.deliveryState.exception;

public class DeliveryNotEditableException extends RuntimeException {
    public DeliveryNotEditableException(Long id) {
        super("Delivery " + id + " cannot be modified when status is READY");
    }
}
