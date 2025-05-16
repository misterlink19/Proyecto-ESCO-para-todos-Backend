package es.uah.acuario.escoparatodos.config.security.jwt;

public interface JwtUtil {
    String generarToken(String email);

    String extraerUsuario(String token);

    boolean validarToken(String token);
}
