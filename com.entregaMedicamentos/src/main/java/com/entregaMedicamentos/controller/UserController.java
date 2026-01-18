package com.entregaMedicamentos.controller;

import com.entregaMedicamentos.entity.UserEntity;
import com.entregaMedicamentos.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/users")
//@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", exposedHeaders = "*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>>listadoUsuarios(){
        List<UserEntity>listado=service.listado();
        if (listado.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(listado);
    }

    @PostMapping
    public ResponseEntity<?>save(@RequestBody UserEntity user){

        Long id= service.save(user);
        if (id == null){
            return ResponseEntity.badRequest().build();
        }

        return  new ResponseEntity<>(Map.of("message","Registro exitoso","id",id), HttpStatus.CREATED);
    }
}
