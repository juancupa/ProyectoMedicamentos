package com.entregaMedicamentos.service;

import com.entregaMedicamentos.dto.MedicamentoDto;
import com.entregaMedicamentos.entity.MedicamentoEntity;
import com.entregaMedicamentos.repository.MedicamentosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicamentoServiceImpl implements MedicamentoService{

    private final MedicamentosRepository repository;

    public MedicamentoServiceImpl(MedicamentosRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<MedicamentoEntity> findAll() {
        return repository.findAll();
    }

      @Override
    public Long save(MedicamentoEntity medicamento) {
       MedicamentoEntity res=  repository.save(medicamento);
         return res.getId();
    }
}
