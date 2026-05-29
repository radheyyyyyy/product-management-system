package com.ecommerce.ProductManagement.service;

import com.ecommerce.ProductManagement.DTO.AdminCreationRequestDTO;
import com.ecommerce.ProductManagement.DTO.SuccessResponseDTO;
import com.ecommerce.ProductManagement.Enums.Role;
import com.ecommerce.ProductManagement.Repository.UsersRepository;
import com.ecommerce.ProductManagement.models.Users;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AdminCreationService {
    private final UsersRepository usersRepository;
    public AdminCreationService(UsersRepository usersRepository){
        this.usersRepository=usersRepository;
    }
    public SuccessResponseDTO createAdmin(AdminCreationRequestDTO input){
        Users user=usersRepository.findByEmail(input.getEmail()).orElseThrow(()-> new UsernameNotFoundException("User not found"));
        user.setRole(Role.ADMIN);
        usersRepository.save(user);
        return new SuccessResponseDTO("Admin creation successful",200);
    }
}
