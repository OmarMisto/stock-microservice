package com.example.stock.service.implementation;

import com.example.stock.dto.*;
import com.example.stock.model.Stock;
import com.example.stock.repository.StockRepository;
import com.example.stock.service.IStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockService implements IStockService {
    private final StockRepository stockRepository;
    @Override
    public StockDto createStockService(long storeId) {
        Stock stock= stockRepository.save(Stock.builder().storeId(storeId).build());
        return StockDto.builder().stockId(stock.getStockId()).storeId(stock.getStoreId()).build();
    }

    @Override
    public Boolean checkStockExistsService(long stockId) {
        return stockRepository.existsById(stockId);
    }
}
