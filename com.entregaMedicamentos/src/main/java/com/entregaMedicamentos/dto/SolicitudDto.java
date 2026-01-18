package com.entregaMedicamentos.dto;

import com.entregaMedicamentos.entity.SolicitudEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SolicitudDto {


    @NotNull(message = "El id del usuario es obligatorio")
    private Long idUser;
    private String nombreUser;
    @NotNull(message = "El id del medicamento es obligatorio")
    private Long idMedicamento;
    private String nombreMedicamento;
    private String numeroOrden;

    private String email;
    private String telefono;
    private  String direccion;

public SolicitudDto(SolicitudEntity entity){


    this.idUser=entity.getUser().getId();
    this.nombreUser=entity.getUser().getUsername();
    this.idMedicamento=entity.getMedicamento().getId();
    this.nombreMedicamento=entity.getMedicamento().getNombre();
    this.numeroOrden=entity.getNumeroOrden();
    this.email=entity.getEmail();
    this.telefono=entity.getTelefono();
    this.direccion=entity.getDireccion();
 }
}
