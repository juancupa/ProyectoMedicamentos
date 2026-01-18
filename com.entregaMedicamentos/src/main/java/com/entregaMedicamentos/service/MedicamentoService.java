package com.entregaMedicamentos.service;

import com.entregaMedicamentos.dto.MedicamentoDto;
import com.entregaMedicamentos.entity.MedicamentoEntity;

import java.util.List;

public interface MedicamentoService {

    List<MedicamentoEntity> findAll();


    Long save(MedicamentoEntity medicamento);
}
