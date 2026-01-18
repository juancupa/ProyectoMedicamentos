package com.entregaMedicamentos.service;

import com.entregaMedicamentos.entity.UserEntity;

import java.util.List;

public interface UserService {

    List<UserEntity>listado();
    Long save (UserEntity userEntity);

}
