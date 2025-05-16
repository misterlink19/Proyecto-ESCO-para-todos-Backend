package es.uah.acuario.escoparatodos.service;

import jakarta.mail.MessagingException;

import java.io.IOException;

public interface MailerService {
    void sendMail(String destinatario, String asunto, String mensaje,String nombre) throws MessagingException, IOException;

    void sendDefaultMail(String destinatario) throws MessagingException, IOException;
}
