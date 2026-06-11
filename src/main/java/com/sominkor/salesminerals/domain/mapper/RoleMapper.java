package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Role;
import com.sominkor.salesminerals.dto.RoleDTO;

public class RoleMapper {

    public RoleDTO toDto(Role mineral) {
        RoleDTO roleDTO = new RoleDTO();

        return roleDTO;
    }

    public Role toEntity(RoleDTO roleDTO) {
        Role role = new Role();

        return role;
    }
}