package com.example.stock.service;

import com.example.stock.dto.StockDto;

public interface IStockService {
    public StockDto createStockService(long storeId);
    Boolean checkStockExistsService(long stockId);

}
