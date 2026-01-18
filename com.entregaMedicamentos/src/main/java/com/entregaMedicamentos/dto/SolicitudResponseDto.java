package com.entregaMedicamentos.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
@Data
@Builder
public class SolicitudResponseDto {
    private Long id;
    private String usuario;
    private String medicamento;
    private String numeroOrden;
    private String email;
    private String telefono;
    private String direccion;
    private LocalDate createdAt;
}
