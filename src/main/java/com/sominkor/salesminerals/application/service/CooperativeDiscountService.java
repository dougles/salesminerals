package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.CooperativeDiscountMapper;
import com.sominkor.salesminerals.domain.model.Cooperative;
import com.sominkor.salesminerals.domain.model.CooperativeDiscount;
import com.sominkor.salesminerals.domain.model.Discount;
import com.sominkor.salesminerals.domain.repository.CooperativeDiscountRepository;
import com.sominkor.salesminerals.domain.repository.CooperativeRepository;
import com.sominkor.salesminerals.domain.repository.DiscountRepository;
import com.sominkor.salesminerals.dto.CooperativeDiscountDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class CooperativeDiscountService {

    private final CooperativeDiscountRepository cooperativeDiscountRepository;
    private final CooperativeRepository cooperativeRepository;
    private final DiscountRepository discountRepository;
    private final CooperativeDiscountMapper cooperativeDiscountMapper;

    public CooperativeDiscountService(CooperativeDiscountRepository cooperativeDiscountRepository, CooperativeDiscountMapper cooperativeDiscountMapper, CooperativeRepository cooperativeRepository, DiscountRepository ciscountRepository) {
        this.cooperativeDiscountRepository = cooperativeDiscountRepository;
        this.cooperativeDiscountMapper = cooperativeDiscountMapper;
        this.cooperativeRepository = cooperativeRepository;
        this.discountRepository = ciscountRepository;
    }

    public List<CooperativeDiscountDTO> getDiscountsByCooperativeId(Long cooperativeId) {
        List<CooperativeDiscount>  cooperativeDiscounts = cooperativeDiscountRepository.findByCooperativeId(cooperativeId);

        return cooperativeDiscounts.stream().map(cooperativeDiscountMapper::toDto).toList();
    }


    @Transactional
    public CooperativeDiscountDTO createCooperativeDiscount(CooperativeDiscountDTO discountDTO) {
        CooperativeDiscount cooperativeDiscount = cooperativeDiscountMapper.toEntity(discountDTO);

        Cooperative cooperative = cooperativeRepository.findById(discountDTO.getCooperativeId())
                .orElseThrow(() -> new ResourceNotFoundException("Cooperative not found with id: " + discountDTO.getCooperativeId()));
        Discount discount = discountRepository.findById(discountDTO.getDiscountId())
                .orElseThrow(() -> new ResourceNotFoundException("Discount not found with id: " + discountDTO.getDiscountId()));
        cooperativeDiscount.setCooperative(cooperative);
        cooperativeDiscount.setDiscount(discount);

        cooperativeDiscount = cooperativeDiscountRepository.save(cooperativeDiscount);

        return cooperativeDiscountMapper.toDto(cooperativeDiscount);
    }

    @Transactional
    public CooperativeDiscountDTO updateCooperativeDiscount(long discountId, CooperativeDiscountDTO discountDTO) {

        CooperativeDiscount cooperativeDiscount = cooperativeDiscountMapper.toEntity(discountDTO);

        Cooperative cooperative = cooperativeRepository.findById(discountDTO.getCooperativeId())
                .orElseThrow(() -> new ResourceNotFoundException("Cooperative not found with id: " + discountDTO.getCooperativeId()));
        Discount discount = discountRepository.findById(discountDTO.getDiscountId())
                .orElseThrow(() -> new ResourceNotFoundException("Discount not found with id: " + discountDTO.getDiscountId()));
        cooperativeDiscount.setCooperative(cooperative);
        cooperativeDiscount.setDiscount(discount);

        cooperativeDiscount = cooperativeDiscountRepository.save(cooperativeDiscount);

        return cooperativeDiscountMapper.toDto(cooperativeDiscount);
    }

    public void deleteCooperativeDiscount(long cooperativeDiscountId) {
        cooperativeDiscountRepository.deleteById(cooperativeDiscountId);
    }


}
