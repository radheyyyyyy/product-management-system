package com.ecommerce.ProductManagement.Mapper;

import com.ecommerce.ProductManagement.DTO.AuthRequestDTO;
import com.ecommerce.ProductManagement.models.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {
    Users toEntity(AuthRequestDTO dto);
}
