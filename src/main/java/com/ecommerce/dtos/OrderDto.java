package com.ecommerce.dtos;
import com.ecommerce.validate.OrderStatusValidate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    @NotNull
    private String orderId;
    @OrderStatusValidate
    private String orderStatus = "PENDING";
    @NotNull
    private String paymentStatus="NOTPAID";
    private int orderAmount;
    @NotNull
    private String billingAddress;
    @NotNull
    private String billingPhone;
    @NotNull @Size(max = 20)
    private String billingName;
    @NotNull
    private Date orderedDate;
    @NotNull
    private Date deliveredDate;
    private UserDto userDto;
    private List<OrderItemDto> orderItemDto = new ArrayList<>();
}
