package com.customer.deliveryState.dao;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Delivery")
public class DeliveryEntity {

    @Id
    @GeneratedValue
    @Column(name = "ID")
    private Long id;

    @Valid
    @NotBlank
    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "DELIVERY_SLOT")
    private String deliverySlot;

    @Column(name = "STATUS")
    @Enumerated(EnumType.STRING)
    private DeliveryStatusEnum status;
}
