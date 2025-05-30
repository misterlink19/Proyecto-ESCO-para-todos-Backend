package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.model.Ocupacion;
import es.uah.acuario.escoparatodos.repository.OcupacionRepository;
import es.uah.acuario.escoparatodos.service.OcupacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OcupacionServiceImpl implements OcupacionService {

    @Autowired
    private OcupacionRepository repo;

    @Override
    public List<Ocupacion> ocupaciones() {
        return repo.findAll();
    }

    @Override
    public Ocupacion obtenerPorId(String id) {
        return repo.findById(id).orElse(null);
    }
}
