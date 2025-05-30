package es.uah.acuario.escoparatodos.service;

import es.uah.acuario.escoparatodos.model.Ocupacion;

import java.util.List;

public interface OcupacionService {

    List<Ocupacion> ocupaciones();

    Ocupacion obtenerPorId(String id);
}
