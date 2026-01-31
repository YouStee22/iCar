package com.example.icar.service.email;

import com.example.icar.models.User;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.boot.context.properties.ConfigurationProperties;


import java.util.Properties;

@Service
public class EmailClient {

//    private final String username = "icarservi@gmail.com";              //To przeniesc do application.properties
//
//    private final String password = "pxhy lofy exqk arao";
    @Value("${icar.emailUsername}")
    private String username;

    @Value("${icar.emailPassword}")
    private String password;

    public void sendVerificationCode(User user, int verificationCode) {

        sendEmail(user.getEmail(),  "Wiadomość wygenerowana automatycznie – prosimy na nią nie odpowiadać.\n\n" +
                "Witaj " + user.getName() + " w usłudze iCar.\n" +
                "Twój adres e-mail został użyty do zarejestrowania konta w naszym serwisie.\n\n" +
                "Poniżej wysyłamy wygenerowany kod do aktywacji konta:\n" +
                verificationCode + "\n\n" +
                "Dziękujemy za skorzystanie z naszego serwisu.\n\n" +
                "Pozdrawiamy\n" +
                "Zespół iCar.");
    }

    private void sendEmail(String adresEmail, String text) {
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

            message.setText(text);

            Transport.send(message);
            System.out.println("EMAIL SENT ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



