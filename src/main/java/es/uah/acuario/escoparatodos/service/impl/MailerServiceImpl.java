package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.MailerService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Service
public class MailerServiceImpl implements MailerService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private LogService logService;

    private void sendMailHtml(String destinatario, String asunto, String mensajeHtml) throws MessagingException, IOException {

        MimeMessage mensaje = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

        helper.setTo(destinatario);
        helper.setSubject(asunto);

        helper.setText(mensajeHtml, true);

        ClassPathResource imagen = new ClassPathResource("images/logo.png");
        helper.addInline("escoLogo", imagen);
        logService.info("Se envió un correo electrónico a " + destinatario);
        mailSender.send(mensaje);
    }

    @Override
    public void sendMail(String destinatario, String asunto, String mensaje, String nombre) throws MessagingException, IOException {
        ClassPathResource resource = new ClassPathResource("htmlMessages/plantilla.html");
        String contenido = "";
        try(InputStream inputStream = resource.getInputStream()){
             contenido = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException e) {
            e.printStackTrace();
        }
        String cuerpoFinal = contenido.replace("${contenido}", mensaje).replace("${nombre}", nombre);

        sendMailHtml(destinatario,asunto, cuerpoFinal);
    }


    @Override
    public void sendDefaultMail(String destinatario) throws MessagingException, IOException {
        ClassPathResource resource = new ClassPathResource("htmlMessages/defaultResponse.html");
        String contenido = "";
        try(InputStream inputStream = resource.getInputStream()){
            contenido = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException e) {
            e.printStackTrace();
        }
        sendMailHtml(destinatario,"Confirmación de solicitud recibida", contenido);
    }
}
