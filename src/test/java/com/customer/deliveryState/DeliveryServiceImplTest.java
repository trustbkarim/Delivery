package com.customer.deliveryState;

import com.customer.deliveryState.dao.DeliveryEntity;
import com.customer.deliveryState.dao.DeliveryStatusEnum;
import com.customer.deliveryState.exception.DeliveryNotEditableException;
import com.customer.deliveryState.exception.DeliveryNotFoundException;
import com.customer.deliveryState.mapper.DeliveryMapper;
import com.customer.deliveryState.records.UpdateDeliveryRequest;
import com.customer.deliveryState.repository.DeliveryRepository;
import com.customer.deliveryState.service.impl.DeliveryServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DeliveryServiceImplTest {

    @Mock
    private DeliveryRepository repository;

    @Mock
    private DeliveryMapper mapper;

    @InjectMocks
    private DeliveryServiceImpl deliveryService;

    @Test
    void shouldReturnResponseWhenExists() {

        Long id = 1L;

        DeliveryEntity deliveryEntity = new DeliveryEntity();
        deliveryEntity.setId(id);
        deliveryEntity.setStatus(DeliveryStatusEnum.READY);

        when(repository.findById(id)).thenReturn(Optional.of(deliveryEntity));

        deliveryService.getDelivery(id);

        verify(repository).findById(id);
        verify(mapper).toResponse(deliveryEntity);
    }

    @Test
    void shouldReturnExceptionWhenNotExists() {

        Long id = 99L;
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> deliveryService.getDelivery(id))
                .isInstanceOf(DeliveryNotFoundException.class)
                .hasMessageContaining(String.valueOf(id));

        verify(repository).findById(id);
    }

    @Test
    void shouldNotUpdateWhenStatusIsReady() {

        Long id = 2L;
        DeliveryEntity deliveryEntity = new DeliveryEntity();
        deliveryEntity.setId(id);
        deliveryEntity.setStatus(DeliveryStatusEnum.READY);

        UpdateDeliveryRequest request = new UpdateDeliveryRequest("Rabat", null);

        when(repository.findById(id)).thenReturn(Optional.of(deliveryEntity));

        assertThatThrownBy(() -> deliveryService.updateDelivery(id, request))
                .isInstanceOf(DeliveryNotEditableException.class)
                .hasMessageContaining(String.valueOf(id));

        verify(repository, never()).save(any());
    }
}
