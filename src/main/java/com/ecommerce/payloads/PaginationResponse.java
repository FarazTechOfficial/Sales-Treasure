package com.ecommerce.payloads;

import lombok.*;
import org.springframework.data.domain.Sort;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaginationResponse<T> {
    private List<T> data;
    private int page;
    private int size;
    private Sort sorted;
    private long totalElements;
}
