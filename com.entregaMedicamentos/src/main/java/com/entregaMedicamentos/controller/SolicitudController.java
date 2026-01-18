package com.entregaMedicamentos.controller;

import com.entregaMedicamentos.dto.SolicitudDto;
import com.entregaMedicamentos.dto.SolicitudResponseDto;
import com.entregaMedicamentos.entity.SolicitudEntity;
import com.entregaMedicamentos.service.SolicitudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/solicitud")
//@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", exposedHeaders = "*")
public class SolicitudController {

    private final SolicitudService service;

    public SolicitudController(SolicitudService service) {
        this.service = service;
    }


    @GetMapping
    List<SolicitudResponseDto>listadoSolicitudes(){
    return service.listaSolicitud();
    }

    @PostMapping
public ResponseEntity<?> crear(@RequestBody SolicitudDto solicitud){
        SolicitudEntity entity= service.save(solicitud);

return ResponseEntity.status(HttpStatus.CREATED)
        .body(Map.of("id",entity.getId(),"message","solicitud creada correctamente"));
}

}
