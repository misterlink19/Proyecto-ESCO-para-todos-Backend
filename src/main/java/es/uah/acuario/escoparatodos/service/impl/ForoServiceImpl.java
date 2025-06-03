package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.dto.MessageRequestDTO;
import es.uah.acuario.escoparatodos.dto.MessageResponseDTO;
import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.model.MensajeId;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.repository.ForoRepository;
import es.uah.acuario.escoparatodos.repository.MensajeRepository;
import es.uah.acuario.escoparatodos.repository.UsuarioRepository;
import es.uah.acuario.escoparatodos.service.ForoService;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ForoServiceImpl implements ForoService {

    @Autowired
    private ForoRepository foroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LogService logService;

    @Autowired
    private MensajeRepository mensajeRepository;
    @Autowired
    private UsuarioService usuarioService;

    @Override
    public List<Foro> listarForos(){
        return foroRepository.findAll();
    }
    @Override
    public Foro obtenerForo(Long id){
        return foroRepository.findById(id).orElse(null);
    }

    @Override
    public Foro crearForo(Foro foro){
        Foro result = foroRepository.save(foro);
        logService.info("Foro creado: " +result.getTitulo());
        return result;
    }
    @Override
    public boolean eliminarForo(Long id) {
        if (foroRepository.existsById(id)) {
            foroRepository.deleteById(id);
            logService.info("Foro eliminado con id: " +id);
            return true;
        } else {
            return false;
        }
    }
    @Override
    public boolean suscribirseAForo(Long id, String email) {
        Optional<Foro> foroOpt = foroRepository.findById(id);
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);

        if (foroOpt.isEmpty() || usuarioOpt.isEmpty()) {
            return false;
        }

        Foro foro = foroOpt.get();
        Usuario usuario = usuarioOpt.get();

        if (!foro.getSuscriptores().contains(usuario)) {
            foro.getSuscriptores().add(usuario);
            foroRepository.save(foro);
            logService.info("Usuario " + usuario.getEmail() + " suscrito correctamente a: "+ foro.getTitulo());
        }

        return true;
    }

    @Override
    public List<Usuario> getSuscriptores(Long id){
        return getForoWithSuscriptores(id).getSuscriptores();
    }

    @Override
    public List<Mensaje> listarMensajeDeForo(Long id){
        return foroRepository.findById(id)
                .map(Foro::getMensajes)
                .orElse(null);
    }

    @Override
    public MessageResponseDTO enviarMensaje(MessageRequestDTO dto, Long foroId, String email) {

        Foro forum = foroRepository.findById(foroId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Foro no encontrado"));

        LocalDateTime timestamp = LocalDateTime.now();

        Mensaje message = new Mensaje();
        message.setId(new MensajeId(email, timestamp, forum.getId()));
        message.setContenido(dto.getContent());
        message.setForo(forum);

        mensajeRepository.save(message);
        forum.setLastUpdate(timestamp);
        foroRepository.save(forum);
        logService.chat(email, forum);

        return new MessageResponseDTO(email, dto.getContent(), timestamp,usuarioService.findByEmail(email).getNombre());
    }

    @Override
    public boolean cancelarSuscripcion(Long id, String email) {
        Optional<Foro> foroOpt = foroRepository.findById(id);
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);

        if (foroOpt.isEmpty() || usuarioOpt.isEmpty()) {
            return false;
        }

        Foro foro = foroOpt.get();
        Usuario usuario = usuarioOpt.get();

        if (foro.getSuscriptores().remove(usuario)) {
            foroRepository.save(foro);
            logService.info("Suscripcion cancelada correctamente a: "+ foro.getTitulo()+", del usuario: "+email);
            return true;
        }
        return false;
    }

    @Override
    public Foro getForoWithSuscriptores(Long id){
        return foroRepository.findByIdWithSuscriptores(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Foro no encontrado"));
    }

}
