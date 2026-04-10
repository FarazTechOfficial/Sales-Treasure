package com.ecommerce.transfer;

import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.entities.OrderItem;

import java.util.List;

public interface Transformer<E,D> {
    List<OrderItem> toEntityList(List<OrderItemDto> dto);

    D toDto(E entity);
    E toEntity(D dto);
    E toUpdate(E entity, D dto);
    List<D> toDtoList(List<E> entity);
}
