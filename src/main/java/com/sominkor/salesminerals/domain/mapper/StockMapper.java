package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Stock;
import com.sominkor.salesminerals.dto.StockDTO;
import org.springframework.stereotype.Component;

@Component
public class StockMapper {

    public StockDTO toDto(Stock stock) {
        StockDTO stockDTO = new StockDTO();
        stockDTO.setId(stock.getId());
        stockDTO.setName(stock.getName());
        stockDTO.setCreatedAt(stock.getCreatedAt());
        stockDTO.setUpdatedAt(stock.getUpdatedAt());

        return stockDTO;
    }

    public Stock toEntity(StockDTO stockDTO) {
        Stock stock = new Stock();
        stock.setId(stockDTO.getId());
        stock.setName(stockDTO.getName());
        stock.setCreatedAt(stockDTO.getCreatedAt());
        stock.setUpdatedAt(stockDTO.getUpdatedAt());

        return stock;
    }
}