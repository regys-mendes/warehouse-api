package com.regysmendes.warehouse_api.controller;

import com.regysmendes.warehouse_api.dto.RegisterRequestDTO;
import com.regysmendes.warehouse_api.entities.User;
import com.regysmendes.warehouse_api.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/auth")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }


    @PostMapping(value = "/register")
    public ResponseEntity<Void> userRegister(@RequestBody @Valid RegisterRequestDTO requestDTO){
        service.register(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
