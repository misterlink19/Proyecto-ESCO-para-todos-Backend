package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.FormularioConsultaRequest;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.MailerService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/correo")
public class CorreoController {

    @Autowired
    private  MailerService mailerService;

    @Autowired
    private LogService logerService;

    @PostMapping()
    public String enviarCorreo(@RequestBody FormularioConsultaRequest formulario){
        try {
            mailerService.sendMail(formulario.getUsuario(),formulario.getAsunto(), formulario.getMensaje(), formulario.getNombre());
            return "Se ha enviado el correo";
        } catch (MessagingException | IOException e ) {
            logerService.error("No se pudo enviar el correo");
            return "No se pudo enviar el correo";
        }
    }
}
