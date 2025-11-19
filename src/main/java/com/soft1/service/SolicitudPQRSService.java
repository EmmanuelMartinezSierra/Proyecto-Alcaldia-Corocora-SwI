package com.soft1.service;

import com.soft1.entity.SolicitudPQRS;
import com.soft1.repository.SolicitudPQRSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SolicitudPQRSService {

    @Autowired
    private SolicitudPQRSRepository repository;

    @Transactional
    public SolicitudPQRS guardarSolicitud(SolicitudPQRS solicitud) {
        return repository.save(solicitud);
    }
}
