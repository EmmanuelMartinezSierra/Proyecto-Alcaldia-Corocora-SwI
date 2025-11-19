package com.soft1.repository;

import com.soft1.entity.SolicitudPQRS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudPQRSRepository extends JpaRepository<SolicitudPQRS, Long> {
    // Puedes agregar métodos personalizados si los necesitas
}
