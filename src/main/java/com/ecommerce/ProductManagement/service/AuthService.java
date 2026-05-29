package com.ecommerce.ProductManagement.service;

import com.ecommerce.ProductManagement.DTO.AuthRequestDTO;
import com.ecommerce.ProductManagement.DTO.AuthResponseDTO;
import com.ecommerce.ProductManagement.Enums.Role;
import com.ecommerce.ProductManagement.Mapper.AuthMapper;
import com.ecommerce.ProductManagement.Repository.UsersRepository;
import com.ecommerce.ProductManagement.exception.UserAlreadyExists;
import com.ecommerce.ProductManagement.models.Users;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Data
@Service
public class AuthService {
    private final UsersRepository usersRepository;
    private final AuthMapper authMapper;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    public AuthService(PasswordEncoder passwordEncoder,UsersRepository usersRepository,AuthMapper authMapper,JwtService jwtService,AuthenticationManager authenticationManager){
        this.usersRepository=usersRepository;
        this.authMapper=authMapper;
        this.jwtService=jwtService;
        this.authenticationManager=authenticationManager;
        this.passwordEncoder=passwordEncoder;
    }
    public ResponseEntity<AuthResponseDTO> register(AuthRequestDTO input){
        Users user=authMapper.toEntity(input);
        if(usersRepository.findByEmail(input.getEmail()).isPresent()){
            throw new UserAlreadyExists("User already exists. Go to login");
        }
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setRole(Role.USER);
        usersRepository.save(user);
        return ResponseEntity.ok(new AuthResponseDTO(jwtService.generateToken(user),200,"true"));
    }
    public ResponseEntity<AuthResponseDTO> login(AuthRequestDTO input){
        Authentication a=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(input.getEmail(),input.getPassword()));
        return ResponseEntity.ok(new AuthResponseDTO(jwtService.generateToken((Users) a.getPrincipal()),200,"true"));
    }
}
