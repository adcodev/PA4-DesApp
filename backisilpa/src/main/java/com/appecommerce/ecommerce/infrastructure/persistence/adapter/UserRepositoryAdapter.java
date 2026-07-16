package com.appecommerce.ecommerce.infrastructure.persistence.adapter;

import com.appecommerce.ecommerce.core.entity.User;
import com.appecommerce.ecommerce.core.usecase.dto.request.UserRequest;
import com.appecommerce.ecommerce.core.usecase.port.out.UserRepositoryPort;
import com.appecommerce.ecommerce.infrastructure.persistence.entity.UserJpaEntity;
import com.appecommerce.ecommerce.infrastructure.persistence.jpa.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {
    private final UserRepository userRepository;

    public UserRepositoryAdapter(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user){
        UserJpaEntity entity = toEntity(user);
        UserJpaEntity saved = userRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<User> findById(UUID id){
        return userRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<User> findAll(){
        return userRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public User update(UUID id, UserRequest request){
        UserJpaEntity entity = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        entity.setRole(request.getRole());

        UserJpaEntity saved = userRepository.save(entity);
        return toDomain(saved);
    }
    @Override
    public void delete(UUID id){
        userRepository.deleteById(id);
    }
    private UserJpaEntity toEntity(User user){
        UserJpaEntity entity = new UserJpaEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        entity.setRole(user.getRole());
        return entity;
    }

    private User toDomain(UserJpaEntity entity){
        User user = new User();
        user.setId(entity.getId());
        user.setName(entity.getName());
        user.setEmail(entity.getEmail());
        user.setRole(entity.getRole());
        return user;
    }
}
