package com.entregaMedicamentos.repository;

import com.entregaMedicamentos.entity.MedicamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
public interface MedicamentosRepository extends JpaRepository<MedicamentoEntity,Long> {
}
