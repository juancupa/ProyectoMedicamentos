package com.entregaMedicamentos.dto;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MedicamentoDto {

    private String nombre;
    private boolean isNoPos;
}
