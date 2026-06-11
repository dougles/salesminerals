package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.CooperativeDiscount;
import com.sominkor.salesminerals.dto.CooperativeDiscountDTO;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CooperativeDiscountMapper {

    private final CooperativeMapper cooperativeMapper;

    private final DiscountMapper discountMapper;

    public CooperativeDiscountMapper(CooperativeMapper cooperativeMapper, DiscountMapper discountMapper) {
        this.cooperativeMapper = cooperativeMapper;
        this.discountMapper = discountMapper;
    }

    public CooperativeDiscountDTO toDto(CooperativeDiscount discount) {
        CooperativeDiscountDTO discountDTO = new CooperativeDiscountDTO();
        discountDTO.setId(discount.getId());
        discountDTO.setDiscountValue(discount.getDiscountValue());

        Optional.ofNullable(discount.getDiscount())
                .ifPresent(discount1 ->  discountDTO.setDiscount(discountMapper.toDto(discount1)) );

        Optional.ofNullable(discount.getCooperative())
                .ifPresent(cooperative ->  discountDTO.setCooperative(cooperativeMapper.toDto(cooperative)));


        return discountDTO;
    }

    public CooperativeDiscount toEntity(CooperativeDiscountDTO discountDTO) {
        CooperativeDiscount discount = new CooperativeDiscount();

        discount.setId(discountDTO.getId());
        discount.setId(discountDTO.getId());
        discount.setDiscountValue(discountDTO.getDiscountValue());

        Optional.ofNullable(discountDTO.getDiscount())
                .ifPresent(discount1 ->  discount.setDiscount(discountMapper.toEntity(discount1)) );

        Optional.ofNullable(discountDTO.getCooperative())
                .ifPresent(cooperative ->  discount.setCooperative(cooperativeMapper.toEntity(cooperative)));

        return discount;
    }
}
