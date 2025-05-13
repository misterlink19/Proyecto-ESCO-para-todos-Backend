package es.uah.acuario.escoparatodos.service;

import es.uah.acuario.escoparatodos.model.Foro;

public interface LogService {

    void info(String message);

    void error(String message);

    void chat(String user, Foro foro);
}
