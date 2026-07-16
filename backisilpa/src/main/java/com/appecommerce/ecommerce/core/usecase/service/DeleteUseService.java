package com.appecommerce.ecommerce.core.usecase.service;

import com.appecommerce.ecommerce.core.usecase.port.in.DeleteUserCase;
import com.appecommerce.ecommerce.core.usecase.port.out.UserRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteUseService implements DeleteUserCase {
    private final UserRepositoryPort userRepositoryPort;

    public DeleteUseService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }
    public void delete(UUID id){
        userRepositoryPort.delete(id);
    };
}
