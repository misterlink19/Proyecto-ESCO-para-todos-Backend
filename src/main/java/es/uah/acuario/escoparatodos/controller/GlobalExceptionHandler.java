package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.ErrorResponse; // Importa tu DTO de error
import es.uah.acuario.escoparatodos.exception.UsuarioYaExisteException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException; // Importar BadCredentialsException
import org.springframework.security.core.AuthenticationException; // Importar AuthenticationException
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsuarioYaExisteException.class)
    public ResponseEntity<ErrorResponse> manejarUsuarioExistente(UsuarioYaExisteException ex) { // Cambiado a ErrorResponse
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> manejarBadCredentialsException(BadCredentialsException ex) {
        // Un 401 Unauthorized es el código estándar para credenciales inválidas.
        // El mensaje es genérico para no revelar si el correo existe o no por seguridad.
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorResponse("Correo electrónico o contraseña incorrectos."));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> manejarAuthenticationException(AuthenticationException ex) {
        // Este manejador captura cualquier otra excepción de autenticación que no sea BadCredentialsException,
        // por ejemplo, si un usuario está deshabilitado.
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorResponse("Error de autenticación: " + ex.getMessage()));
    }

    // Opcional: Un manejador genérico para cualquier otra excepción no capturada
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejarTodasLasExcepciones(Exception ex) {
        // Loggear el error para debugging
        System.err.println("Se ha producido un error inesperado: " + ex.getMessage());
        ex.printStackTrace(); // Esto ayudará a ver el stack trace en el log

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Ocurrió un error inesperado en el servidor."));
    }
}