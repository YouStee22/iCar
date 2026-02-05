package com.example.icar.service.email;

import com.example.icar.models.User;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.util.Properties;

@Service
public class EmailClient {                          //Jakis fajny sposób na wyłączneie maili gdy pracuje nad kodem? bo spamują

    @Value("${icar.emailUsername}")
    private String username;

    @Value("${icar.emailPassword}")
    private String password;

    @Value("${icar.appBaseUrl:http://localhost:8080}")
    private String appBaseUrl;

    public void sendVerificationCode(User user, int verificationCode) {

        sendEmail(user.getEmail(), "Kod weryfikacyjny iCar", "Wiadomość wygenerowana automatycznie – prosimy na nią nie odpowiadać.\n\n" +
                "Witaj " + user.getName() + " w usłudze iCar.\n" +
                "Twój adres e-mail został użyty do zarejestrowania konta w naszym serwisie.\n\n" +
                "Poniżej wysyłamy wygenerowany kod do aktywacji konta:\n" +
                verificationCode + "\n\n" +
                "Dziękujemy za skorzystanie z naszego serwisu.\n\n" +
                "Pozdrawiamy\n" +
                "Zespół iCar.");
    }

    public void sendEmailWithRequestToAddCar(User owner, User userToAdd, String token) {
        String confirmUrl = appBaseUrl + "/api/invitations/confirm?token=" + token;

        sendEmail(owner.getEmail(), "Prośba o dołączenie do pojazdu", "Wiadomość wygenerowana automatycznie – prosimy na nią nie odpowiadać.\n\n" +
                "Witaj " + owner.getName() + ".\n" +
                "Uzytkownik " + userToAdd.getName() + " (" + userToAdd.getEmail() + ") chce dołączyć jako właściciel.\n\n" +
                "Kliknij poniższy link aby zaakceptować:\n" +
                confirmUrl + "\n\n" +
                "\n\n" +
                "Dziękujemy za skorzystanie z naszego serwisu.\n\n" +
                "Pozdrawiamy\n" +
                "Zespół iCar.");

        String htmlContent = """
            <div style="font-family: Arial, sans-serif; line-height: 1.6;">
              <p>Wiadomość wygenerowana automatycznie – prosimy na nią nie odpowiadać.</p>
              <p>Witaj %s.</p>
              <p>Użytkownik %s (%s) chce dołączyć jako właściciel.</p>
              <p>
                <a href="%s" style="background:#0b5cff;color:#fff;text-decoration:none;padding:10px 16px;border-radius:6px;display:inline-block;">
                  Akceptuj
                </a>
              </p>
              <p>Jeśli przycisk nie działa, skopiuj ten link do przeglądarki:</p>
              <p>%s</p>
              <p>Dziękujemy za skorzystanie z naszego serwisu.</p>
              <p>Pozdrawiamy<br/>Zespół iCar.</p>
            </div>
            """.formatted(owner.getName(), userToAdd.getName(), userToAdd.getEmail(), confirmUrl, confirmUrl);

        sendHtmlEmail(owner.getEmail(), "Prośba o dołączenie do pojazdu", htmlContent);
    }

    private void sendEmail(String adresEmail, String subject, String text) {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        session.setDebug(true);

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(adresEmail)
            );

            message.setSubject(subject);
            message.setText(text);

            Transport.send(message);
            System.out.println("EMAIL SENT ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendHtmlEmail(String adresEmail, String subject, String htmlContent) {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        session.setDebug(true);

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(adresEmail)
            );
            message.setSubject(subject);
            message.setContent(htmlContent, "text/html; charset=UTF-8");

            Transport.send(message);
            System.out.println("HTML EMAIL SENT ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


