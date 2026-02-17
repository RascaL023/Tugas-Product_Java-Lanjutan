package com.waras.sales_service.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> datas;
    private int page;
    private int size;
    private long totalContents;
    private long totalpages;
}
