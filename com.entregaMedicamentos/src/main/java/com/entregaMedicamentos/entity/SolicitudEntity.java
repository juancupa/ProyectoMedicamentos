package com.entregaMedicamentos.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "solicitud")
@Builder
public class SolicitudEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dedicamento_id",nullable = false)
    private MedicamentoEntity medicamento;

    private String numeroOrden;
    private String email;
    private String telefono;
    private  String direccion;

    private LocalDate createdAt;


    @PrePersist
    void persit(){
        this.createdAt= LocalDate.now();
    }
}
