package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.FormularioConsultaRequest;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.MailerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@Tag(name = "Correo", description = "Gestión de correos electrónicos")
@RestController
@RequestMapping("/correo")
public class CorreoController {

    @Autowired
    private MailerService mailerService;

    @Autowired
    private LogService logerService;

    @Operation(
            summary = "Enviar correo electrónico",
            description = "Envía un correo electrónico a un usuario con el asunto y mensaje proporcionado."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Correo enviado exitosamente",
                    content = @Content(mediaType = "text/plain")
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al enviar el correo",
                    content = @Content(mediaType = "text/plain")
            )
    })
    @PostMapping
    public ResponseEntity<String> enviarCorreo(@Valid @RequestBody FormularioConsultaRequest formulario) {
        try {
            mailerService.sendMail(
                    formulario.getUsuario(),
                    formulario.getAsunto(),
                    formulario.getMensaje(),
                    formulario.getNombre()
            );
            return ResponseEntity.ok("Se ha enviado el correo");
        } catch (MessagingException | IOException e) {
            logerService.error("No se pudo enviar el correo: " + e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("No se pudo enviar el correo");
        }
    }
}
