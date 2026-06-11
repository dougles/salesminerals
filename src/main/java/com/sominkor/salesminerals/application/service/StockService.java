package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.StockMapper;
import com.sominkor.salesminerals.domain.model.Stock;
import com.sominkor.salesminerals.domain.repository.StockRepository;
import com.sominkor.salesminerals.dto.StockDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockService {

    private final StockRepository stockRepository;
    private final StockMapper stockMapper;

    public StockService(StockRepository stockRepository, StockMapper stockMapper) {
        this.stockRepository = stockRepository;
        this.stockMapper = stockMapper;
    }

    @Transactional(readOnly = true)
    public Page<StockDTO> getAllStocks(Pageable pageable) {
        return stockRepository.findAll(pageable).map(stockMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<StockDTO> searchStocks(String name, Pageable pageable) {
        return stockRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(stockMapper::toDto);
    }

    @Transactional(readOnly = true)
    public StockDTO getStockById(long stockId) {
        Stock stock = stockRepository.findById(stockId)
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id: " + stockId));
        return stockMapper.toDto(stock);
    }

    public StockDTO createStock(StockDTO stockDTO) {
        Stock stock = stockMapper.toEntity(stockDTO);
        stock = stockRepository.save(stock);

        return stockMapper.toDto(stock);
    }

    public StockDTO updateStock(long stockId, StockDTO stockDTO) {

        Stock stock = stockMapper.toEntity(stockDTO);

        Stock updatedStock = stockRepository.save(stock);

        return stockMapper.toDto(updatedStock);
    }

    public void deleteStock(long stockId) {
        stockRepository.deleteById(stockId);
    }

}
