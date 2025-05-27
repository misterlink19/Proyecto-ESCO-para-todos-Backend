package es.uah.acuario.escoparatodos;

import es.uah.acuario.escoparatodos.dto.GptApiRequest;
import es.uah.acuario.escoparatodos.dto.GptApiResponse;
import es.uah.acuario.escoparatodos.model.Usuario;

import es.uah.acuario.escoparatodos.repository.UsuarioRepository;

import es.uah.acuario.escoparatodos.service.EscoGptService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;


import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test") // si quieres usar un perfil distinto
public class EscoGptIntegrationTest {

    @Autowired
    private EscoGptService escoGptService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void realCallToExternalApi() {
        // Asegura que exista el usuario
        Usuario user = usuarioRepository.findByEmail("realuser@example.com")
                .orElseGet(() -> {
                    Usuario nuevo = new Usuario();
                    nuevo.setNombre("Test");
                    nuevo.setEmail("realuser@example.com");
                    nuevo.setPassword("test");
                    nuevo.setRol("ROLE_USER");
                    return usuarioRepository.save(nuevo);
                });

        GptApiRequest request = new GptApiRequest();
        request.setInput("Work on a team");
        request.setNumResults(3);
        request.setModel("all-MiniLM-L6-v2");
        request.setSearch_mode(0);

        GptApiResponse response = escoGptService.submitQuery(request, user.getEmail());

        assertNotNull(response);
        System.out.println("Respuesta real: " + response.getMessage());
    }
}
