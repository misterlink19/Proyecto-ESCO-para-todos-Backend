package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.model.Competencia;
import es.uah.acuario.escoparatodos.repository.CompetenciaRepository;
import es.uah.acuario.escoparatodos.service.CompetenciaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompetenciaServiceImpl implements CompetenciaService {

    private final CompetenciaRepository competenciaRepository;

    public CompetenciaServiceImpl(CompetenciaRepository competenciaRepository) {
        this.competenciaRepository = competenciaRepository;
    }
    @Override
    public List<Competencia> obtenerTodas() {
        return competenciaRepository.findAll();
    }
    @Override
    public Competencia obtenerPorId(String id) {
        return competenciaRepository.findById(id).orElse(null);
    }
    @Override
    public Competencia guardar(Competencia competencia) {
        return competenciaRepository.save(competencia);
    }
    @Override
    public void eliminar(String id) {
        competenciaRepository.deleteById(id);
    }
}