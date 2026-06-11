package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Discount;
import com.sominkor.salesminerals.dto.DiscountDTO;
import org.springframework.stereotype.Component;

@Component
public class DiscountMapper {

    public DiscountDTO toDto(Discount discount) {
        DiscountDTO discountDTO = new DiscountDTO();
        discountDTO.setId(discount.getId());
        discountDTO.setName(discount.getName());
        discountDTO.setCreatedAt(discount.getCreatedAt());
        discountDTO.setUpdatedAt(discount.getUpdatedAt());


        return discountDTO;
    }

    public Discount toEntity(DiscountDTO discountDTO) {
        Discount discount = new Discount();

        discount.setId(discountDTO.getId());
        discount.setName(discountDTO.getName());
        discount.setCreatedAt(discountDTO.getCreatedAt());
        discount.setUpdatedAt(discountDTO.getUpdatedAt());

        return discount;
    }
}