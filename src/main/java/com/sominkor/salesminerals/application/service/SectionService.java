package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.SectionMapper;
import com.sominkor.salesminerals.domain.model.Section;
import com.sominkor.salesminerals.domain.model.Stock;
import com.sominkor.salesminerals.domain.repository.SectionRepository;
import com.sominkor.salesminerals.domain.repository.StockRepository;
import com.sominkor.salesminerals.dto.SectionDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SectionService {

    private final SectionRepository sectionRepository;
    private final StockRepository stockRepository;

    private final SectionMapper sectionMapper;


    public SectionService(SectionRepository sectionRepository, SectionMapper sectionMapper, StockRepository stockRepository) {
        this.sectionRepository = sectionRepository;
        this.sectionMapper = sectionMapper;
        this.stockRepository = stockRepository;
    }

    public Page<SectionDTO> getAllStocks(Pageable pageable) {

        return  sectionRepository.findAll(pageable).map(sectionMapper::toDto);
    }

    public Page<SectionDTO> searchStocks(String name, Pageable pageable) {

        return  sectionRepository.findByCodeContainingIgnoreCase(name, pageable)
                .map(sectionMapper::toDto);
    }

    public SectionDTO getStockById(long stockId) {
        Section section = sectionRepository.findById(stockId)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with id: " + stockId));
        return sectionMapper.toDto(section);
    }

    @Transactional
    public SectionDTO createStock(SectionDTO stockDTO) {
        Section section = sectionMapper.toEntity(stockDTO);

        Stock stock = stockRepository.findById(stockDTO.getStockId())
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id: " + stockDTO.getStockId()));
        section.setStock(stock);

        section.setCodeCounter(section.getCode() + "-0");

        section = sectionRepository.save(section);

        return sectionMapper.toDto(section);
    }

    @Transactional
    public SectionDTO updateStock(long stockId, SectionDTO stockDTO) {

        Section section = sectionMapper.toEntity(stockDTO);

        Stock stock = stockRepository.findById(stockDTO.getStockId())
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id: " + stockDTO.getStockId()));
        section.setStock(stock);

        Section updatedStock = sectionRepository.save(section);

        return sectionMapper.toDto(updatedStock);
    }

    public void deleteStock(long stockId) {
         sectionRepository.deleteById(stockId);
    }

}
