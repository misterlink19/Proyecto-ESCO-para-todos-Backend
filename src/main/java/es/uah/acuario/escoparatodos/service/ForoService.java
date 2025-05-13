package es.uah.acuario.escoparatodos.service;

import es.uah.acuario.escoparatodos.dto.MessageRequestDTO;
import es.uah.acuario.escoparatodos.dto.MessageResponseDTO;
import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.model.Usuario;

import java.security.Principal;
import java.util.List;

public interface ForoService {
    List<Foro> listarForos();

    Foro obtenerForo(Long id);

    Foro crearForo(Foro foro);

    boolean eliminarForo(Long id);

    boolean suscribirseAForo(Long id, String email);

    List<Usuario> getSuscriptores(Long id);

    List<Mensaje> listarMensajeDeForo(Long id);

    MessageResponseDTO enviarMensaje(MessageRequestDTO dto, Long foroId, String email);

    boolean cancelarSuscripcion(Long id, String name);

    Foro getForoWithSuscriptores(Long id);
}
