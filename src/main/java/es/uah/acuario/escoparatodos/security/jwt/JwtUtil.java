package es.uah.acuario.escoparatodos.security.jwt;

public interface JwtUtil {
    String generarToken(String email);

    String extraerUsuario(String token);

    boolean validarToken(String token);
}
