package es.uah.acuario.escoparatodos.service;

import es.uah.acuario.escoparatodos.model.Competencia;

import java.util.List;

public interface CompetenciaService {
    List<Competencia> obtenerTodas();

    Competencia obtenerPorId(String id);

    Competencia guardar(Competencia competencia);

    void eliminar(String id);
}
