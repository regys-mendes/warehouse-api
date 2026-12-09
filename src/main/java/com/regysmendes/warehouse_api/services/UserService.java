package com.regysmendes.warehouse_api.services;

import com.regysmendes.warehouse_api.dto.RegisterRequestDTO;
import com.regysmendes.warehouse_api.entities.Company;
import com.regysmendes.warehouse_api.entities.Role;
import com.regysmendes.warehouse_api.entities.User;
import com.regysmendes.warehouse_api.exceptions.EmailAlreadyExistsException;
import com.regysmendes.warehouse_api.repository.CompanyRepository;
import com.regysmendes.warehouse_api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, CompanyRepository companyRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegisterRequestDTO requestDTO) {

        if (userRepository.existsByEmail(requestDTO.email())) {
           throw new EmailAlreadyExistsException("E-mail already registered");
        }

        Company company = new Company();
        company.setName(requestDTO.companyName());
        companyRepository.save(company);

        User user = new User();

        user.setCompany(company);
        user.setName(requestDTO.name());
        user.setEmail(requestDTO.email());
        user.setPassword(passwordEncoder.encode(requestDTO.password()));
        user.setRole(Role.MANAGER);
        userRepository.save(user);

    }


}
