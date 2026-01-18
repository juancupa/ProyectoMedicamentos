package com.entregaMedicamentos.repository;

import com.entregaMedicamentos.entity.SolicitudEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudRepository extends JpaRepository<SolicitudEntity, Long> {

    Page<SolicitudEntity> findAll(Pageable pageable);
}
