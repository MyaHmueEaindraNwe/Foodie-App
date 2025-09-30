package org.example.foodieapi.service;

import org.example.foodieapi.dao.CustomerDao;
import org.example.foodieapi.dao.RoleDao;
import org.example.foodieapi.dto.LoginDto;
import org.example.foodieapi.dto.RegisterDto;
import org.example.foodieapi.entity.Customer;
import org.example.foodieapi.entity.Role;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final RoleDao roleDao;
    private final CustomerDao customerDao;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(RoleDao roleDao, CustomerDao customerDao, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager) {
        this.roleDao = roleDao;
        this.customerDao = customerDao;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }
    @Transactional
    public String register(RegisterDto registerDto){
        Customer customer=new Customer(registerDto.name(),
                registerDto.username(),
                passwordEncoder.encode(registerDto.password()),
                registerDto.email());
        Role userRole = roleDao.findRoleByRoleName("ROLE_USER")
                .get();
        customer.addRole(userRole);
        Customer cus=customerDao.save(customer);
        return cus.getId() + " successfully registered";
    }
    public String login(LoginDto loginDto){
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginDto.getUsername(),
                        loginDto.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return "success login";
    }









}
