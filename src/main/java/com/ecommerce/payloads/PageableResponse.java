package com.ecommerce.payloads;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageableResponse<D> {

    private List<D> Data;
    private int pageSize;
    private int totalElements;
    private int pageNo;
    private int totalPage;
    private boolean lastPage;


}
