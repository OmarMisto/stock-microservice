package com.example.stock.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class StockDto {
    private long stockId;
    private long storeId;
}
