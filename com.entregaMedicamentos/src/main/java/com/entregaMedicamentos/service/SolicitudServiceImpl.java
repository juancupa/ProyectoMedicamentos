package com.entregaMedicamentos.service;

import com.entregaMedicamentos.dto.SolicitudDto;
import com.entregaMedicamentos.dto.SolicitudResponseDto;
import com.entregaMedicamentos.entity.MedicamentoEntity;
import com.entregaMedicamentos.entity.SolicitudEntity;
import com.entregaMedicamentos.entity.UserEntity;
import com.entregaMedicamentos.repository.MedicamentosRepository;
import com.entregaMedicamentos.repository.SolicitudRepository;
import com.entregaMedicamentos.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.ArrayList;
import java.util.List;

@Service
public class SolicitudServiceImpl implements SolicitudService{

    private final MedicamentosRepository medicamentosRepository;
    private final UserRepository userRepository;
    private final SolicitudRepository solicitudRepository;

    public SolicitudServiceImpl(MedicamentosRepository medicamentosRepository, UserRepository userRepository, SolicitudRepository solicitudRepository) {
        this.medicamentosRepository = medicamentosRepository;
        this.userRepository = userRepository;
        this.solicitudRepository = solicitudRepository;
    }

    @Override
    public List<SolicitudResponseDto> listaSolicitud() {
        return solicitudRepository.findAll()
                .stream()
                .map(s -> SolicitudResponseDto.builder()
                        .id(s.getId())
                        .usuario(s.getUser().getUsername())
                        .medicamento(s.getMedicamento().getNombre())
                        .numeroOrden(s.getNumeroOrden())
                        .email(s.getEmail())
                        .telefono(s.getTelefono())
                        .direccion(s.getDireccion())
                        .createdAt(s.getCreatedAt())
                        .build()
                )
                .toList();
    }

    @Override
    public SolicitudEntity save(SolicitudDto dto) {

        MedicamentoEntity medicamento=medicamentosRepository.findById(dto.getIdMedicamento())

                .orElseThrow(()->new RuntimeException("Medicamento no encontrado"));

            if (medicamento.isNoPos()){
                if (dto.getNumeroOrden() == null || dto.getNumeroOrden().isBlank())
                    throw new BadRequestException("El número de orden es obligatorio para medicamentos NO POS");

                if (dto.getDireccion() == null || dto.getDireccion().isBlank())
                    throw new BadRequestException("La dirección es obligatoria para medicamentos NO POS");

                if (dto.getTelefono() == null || dto.getTelefono().isBlank())
                    throw new BadRequestException("El teléfono es obligatorio para medicamentos NO POS");

                if (dto.getEmail() == null || dto.getEmail().isBlank())
                    throw new BadRequestException("El correo electrónico es obligatorio para medicamentos NO POS");
            }

        UserEntity user = userRepository.findById(dto.getIdUser())
                .orElseThrow(()->new RuntimeException("Usuario no encontrado"));

        SolicitudEntity solicitud=SolicitudEntity.builder()
                .user(user)
                .medicamento(medicamento)
                .numeroOrden(dto.getNumeroOrden())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .direccion(dto.getDireccion())
                .build();
        return solicitudRepository.save(solicitud);

    }



    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public class BadRequestException extends RuntimeException {
        public BadRequestException(String message) {
            super(message);
        }
    }
}
