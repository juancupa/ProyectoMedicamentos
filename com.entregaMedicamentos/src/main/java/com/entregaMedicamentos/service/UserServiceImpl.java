package com.entregaMedicamentos.service;

import com.entregaMedicamentos.entity.UserEntity;
import com.entregaMedicamentos.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<UserEntity> listado() {
        return repository.findAll();
    }

    @Override
    public Long save(UserEntity userEntity) {
        UserEntity user=repository.save(userEntity);
        return user.getId();
    }
}
