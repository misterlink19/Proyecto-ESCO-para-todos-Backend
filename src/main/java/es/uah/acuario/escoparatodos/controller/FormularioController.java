package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.FormularioConsultaRequest;
import es.uah.acuario.escoparatodos.model.Formulario;
import es.uah.acuario.escoparatodos.service.FormularioService;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.MailerService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/form")
public class FormularioController {

    @Autowired
    private  MailerService mailerService;

    @Autowired
    private LogService logerService;

    @Autowired
    private FormularioService formularioService;

    @PostMapping()
    public String enviarFormulario(@RequestBody FormularioConsultaRequest formulario){
        try {
            mailerService.sendDefaultMail(formulario.getUsuario());
            formularioService.crearFormulario(new Formulario(formulario.getAsunto(), formulario.getMensaje(), formulario.getNombre(), formulario.getUsuario()));
            return "Se ha enviado el correo";
        } catch (MessagingException | IOException e ) {
            logerService.error("No se pudo enviar el correo");
            return "No se pudo enviar el correo";
        }
    }

    @GetMapping
    public ResponseEntity<List<Formulario>> listarFormularios() {
        return ResponseEntity.ok(formularioService.listarFormularios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Formulario> obtenerFormulario(@PathVariable Long id) {
        Formulario form = formularioService.obtenerFormulario(id);
        if (form == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(form);
    }
}
