package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.MessageRequestDTO;
import es.uah.acuario.escoparatodos.dto.MessageResponseDTO;
import es.uah.acuario.escoparatodos.dto.NotificacionDTO;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.ForoService;
import es.uah.acuario.escoparatodos.service.LogService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.List;

@Controller
public class ChatController {
    
    private final ForoService foroService;
    private final LogService logService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(ForoService foroService, LogService logService, SimpMessagingTemplate messagingTemplate) {
        this.foroService = foroService;
        this.logService = logService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/foros/{foroId}")
    @SendTo("/topic/foros/{foroId}")
    public MessageResponseDTO sendMessage(@Payload MessageRequestDTO dto,
                                          @DestinationVariable Long foroId,
                                          Principal principal) {
        if (principal == null || principal.getName() == null) {
            logService.info("Se intento mandar un mensaje en un foro, sin estar autentificado");
            throw new AccessDeniedException("User not authenticated");
        }
        MessageResponseDTO messageResponseDTO = foroService.enviarMensaje(dto, foroId, principal.getName());

        List<Usuario> usuarios = foroService.getSuscriptores(foroId);
        for (Usuario u : usuarios) {
            if (!u.getEmail().equals(principal.getName())) {
                messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/notifications",
                new NotificacionDTO("Nuevo mensaje en el foro \"" + foroService.obtenerForo(foroId).getTitulo()+ "\""));
                System.out.println("Notificación enviada a " + principal.getName());
            }
        }
        return messageResponseDTO;
    }




}
