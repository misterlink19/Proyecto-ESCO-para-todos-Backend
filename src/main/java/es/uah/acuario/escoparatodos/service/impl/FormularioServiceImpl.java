package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.model.*;
import es.uah.acuario.escoparatodos.repository.FormularioRepository;
import es.uah.acuario.escoparatodos.service.FormularioService;
import es.uah.acuario.escoparatodos.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FormularioServiceImpl implements FormularioService {

    @Autowired
    private final FormularioRepository formularioRepository;
    @Autowired
    private LogService logService;

    public FormularioServiceImpl(FormularioRepository formularioRepository) {
        this.formularioRepository = formularioRepository;
    }

    @Override
    public List<Formulario> listarFormularios(){
        return formularioRepository.findAll();
    }
    @Override
    public Formulario obtenerFormulario(Long id){
        return formularioRepository.findById(id).orElse(null);
    }

    @Override
    public Formulario crearFormulario(Formulario formulario){
        Formulario res = formularioRepository.save(formulario);
        logService.info("Registro de formulario exitoso");
        return res;
    }


}
