package com.entregaMedicamentos.controller;


import com.entregaMedicamentos.entity.MedicamentoEntity;
import com.entregaMedicamentos.service.MedicamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import static java.util.Objects.isNull;

@RestController
@RequestMapping("api/medicamento")
//@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", exposedHeaders = "*")
public class MedicamentoController {

    private final MedicamentoService service;

    public MedicamentoController(MedicamentoService service) {
        this.service = service;
    }
@GetMapping
public ResponseEntity<List<MedicamentoEntity>>listadoMedicamento(){

List<MedicamentoEntity>listado= service.findAll();
      if (listado.isEmpty()){
      return ResponseEntity.noContent().build();
      }
    return ResponseEntity.ok(listado);
  }

  @PostMapping
  public ResponseEntity<?>save(@RequestBody MedicamentoEntity entity){

        Long id= service.save(entity);
    if (id == null){
        return ResponseEntity.badRequest().build();
    }
    return new ResponseEntity<>(Map.of("message","Registro exitoso","id",id), HttpStatus.CREATED);
  }

}
