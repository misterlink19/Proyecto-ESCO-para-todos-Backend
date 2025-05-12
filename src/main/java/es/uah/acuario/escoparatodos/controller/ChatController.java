package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.MessageRequestDTO;
import es.uah.acuario.escoparatodos.dto.MessageResponseDTO;
import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.model.MensajeId;
import es.uah.acuario.escoparatodos.repository.ForoRepository;
import es.uah.acuario.escoparatodos.repository.MensajeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
public class ChatController {

    private final ForoRepository foroRepository;
    private final MensajeRepository mensajeRepository;

    public ChatController(ForoRepository foroRepository, MensajeRepository mensajeRepository) {
        this.foroRepository = foroRepository;
        this.mensajeRepository = mensajeRepository;
    }

    @MessageMapping("/foros/{foroId}")
    @SendTo("/topic/foros/{foroId}")
    public MessageResponseDTO sendMessage(@Payload MessageRequestDTO dto,
                                          @DestinationVariable Long foroId,
                                          Principal principal) {
        if (principal == null || principal.getName() == null) {
            throw new AccessDeniedException("User not authenticated");
        }

        Foro forum = foroRepository.findById(foroId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Forum not found"));

        LocalDateTime timestamp = LocalDateTime.now();

        Mensaje message = new Mensaje();
        message.setId(new MensajeId(principal.getName(), timestamp, forum.getId()));
        message.setContenido(dto.getContent());
        message.setForo(forum);

        mensajeRepository.save(message);

        return new MessageResponseDTO(principal.getName(), dto.getContent(), timestamp);
    }



}
