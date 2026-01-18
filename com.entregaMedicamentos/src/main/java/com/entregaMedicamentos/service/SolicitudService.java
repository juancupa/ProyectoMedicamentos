package com.entregaMedicamentos.service;

import com.entregaMedicamentos.dto.SolicitudDto;
import com.entregaMedicamentos.dto.SolicitudResponseDto;
import com.entregaMedicamentos.entity.SolicitudEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SolicitudService {

    List<SolicitudResponseDto> listaSolicitud();

    SolicitudEntity save(SolicitudDto dto);




}
