package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.DiscountMapper;
import com.sominkor.salesminerals.domain.model.Discount;
import com.sominkor.salesminerals.domain.repository.DiscountRepository;
import com.sominkor.salesminerals.dto.DiscountDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DiscountService {

    private final DiscountRepository discountRepository;
    private final DiscountMapper discountMapper;

    public DiscountService(DiscountRepository discountRepository, DiscountMapper discountMapper) {
        this.discountRepository = discountRepository;
        this.discountMapper = discountMapper;
    }

    @Transactional(readOnly = true)
    public Page<DiscountDTO> getAllDiscounts(Pageable pageable) {
        return discountRepository.findAll(pageable).map(discountMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<DiscountDTO> searchDiscounts(String name, Pageable pageable) {
        return discountRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(discountMapper::toDto);
    }

    @Transactional(readOnly = true)
    public DiscountDTO getDiscountById(long discountId) {
        Discount discount = discountRepository.findById(discountId)
                .orElseThrow(() -> new ResourceNotFoundException("Discount not found with id: " + discountId));
        return discountMapper.toDto(discount);
    }

    public DiscountDTO createDiscount(DiscountDTO discountDTO) {
        Discount discount = discountMapper.toEntity(discountDTO);
        discount = discountRepository.save(discount);

        return discountMapper.toDto(discount);
    }

    public DiscountDTO updateDiscount(long discountId, DiscountDTO discountDTO) {

        Discount discount = discountMapper.toEntity(discountDTO);

        Discount updatedDiscount = discountRepository.save(discount);

        return discountMapper.toDto(updatedDiscount);
    }

    public void deleteDiscount(long discountId) {
         discountRepository.deleteById(discountId);
    }

}
