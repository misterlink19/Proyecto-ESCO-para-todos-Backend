package es.uah.acuario.escoparatodos.service;

import es.uah.acuario.escoparatodos.model.Formulario;

import java.util.List;

public interface FormularioService {
    List<Formulario> listarFormularios();

    Formulario obtenerFormulario(Long id);

    Formulario crearFormulario(Formulario formulario);
}
