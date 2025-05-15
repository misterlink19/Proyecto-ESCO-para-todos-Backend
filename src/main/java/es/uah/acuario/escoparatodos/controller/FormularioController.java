package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.FormularioConsultaRequest;
import es.uah.acuario.escoparatodos.model.Formulario;
import es.uah.acuario.escoparatodos.service.FormularioService;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.MailerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Tag(name = "Formulario", description = "Gestión de formularios enviados por usuarios")
@RestController
@RequestMapping("/form")
public class FormularioController {

    @Autowired
    private MailerService mailerService;

    @Autowired
    private LogService logerService;

    @Autowired
    private FormularioService formularioService;

    @Operation(summary = "Enviar formulario", description = "Envía un formulario y guarda los datos en la base de datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formulario enviado exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error al enviar el correo o guardar el formulario",  useReturnTypeSchema = false, content = @Content())
    })
    @PostMapping
    public ResponseEntity<String> enviarFormulario(@RequestBody FormularioConsultaRequest formulario) {
        try {
            mailerService.sendDefaultMail(formulario.getUsuario());
            formularioService.crearFormulario(
                    new Formulario(
                            formulario.getAsunto(),
                            formulario.getMensaje(),
                            formulario.getNombre(),
                            formulario.getUsuario()
                    )
            );
            return ResponseEntity.ok("Se ha registrado el formulario correctamente");
        } catch (MessagingException | IOException e) {
            logerService.error("No se pudo enviar el correo: " + e.getMessage());
            return ResponseEntity.status(500).body("No se registrar el formulario, intente más tarde");
        }
    }

    @Operation(summary = "Listar formularios", description = "Devuelve todos los formularios almacenados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    @GetMapping
    public ResponseEntity<List<Formulario>> listarFormularios() {
        return ResponseEntity.ok(formularioService.listarFormularios());
    }

    @Operation(summary = "Obtener un formulario concreto", description = "Devuelve un formulario por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formulario encontrado"),
            @ApiResponse(responseCode = "404", description = "Formulario no encontrado",  useReturnTypeSchema = false, content = @Content())
    })
    @GetMapping("/{id}")
    public ResponseEntity<Formulario> obtenerFormulario(@PathVariable Long id) {
        Formulario form = formularioService.obtenerFormulario(id);
        if (form == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(form);
    }
}
