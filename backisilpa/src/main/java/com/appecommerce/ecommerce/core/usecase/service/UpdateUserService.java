package com.appecommerce.ecommerce.core.usecase.service;

import com.appecommerce.ecommerce.core.entity.User;
import com.appecommerce.ecommerce.core.usecase.dto.request.UserRequest;
import com.appecommerce.ecommerce.core.usecase.port.in.UpdateUseCase;
import com.appecommerce.ecommerce.core.usecase.port.out.UserRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateUserService implements UpdateUseCase {
    private final UserRepositoryPort userRepositoryPort;

    public UpdateUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    public User update(UUID id, UserRequest request){
        return userRepositoryPort.update(id, request);
    }
}
