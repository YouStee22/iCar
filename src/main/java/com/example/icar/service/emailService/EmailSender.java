package com.example.icar.service.emailService;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;


public class EmailSender {

    private String emailToSend;

    private final String username = "icarservi@gmail.com";

    private final String password = "pxhy lofy exqk arao";

    private String nameOfUser;

    private int verificationCode;

    public EmailSender(final String emailToSend, final String nameOfUser, final int verificationCode) {
        this.emailToSend = emailToSend;
        this.nameOfUser = nameOfUser;
        this.verificationCode = verificationCode;

        sendVerificationCode();
    }

    //Dlaczego jak zmienie na private metode to nie moge sie dostac do prywatnych pol???
    public void sendVerificationCode() {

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
                    InternetAddress.parse(emailToSend)
            );

            message.setText(
                    "Wiadomość wygenerowana automatycznie – prosimy na nią nie odpowiadać.\n\n" +
                            "Witaj " + nameOfUser + " w usłudze iCar.\n" +
                            "Twój adres e-mail został użyty do zarejestrowania konta w naszym serwisie.\n\n" +
                            "Poniżej wysyłamy wygenerowany kod do aktywacji konta:\n" +
                            verificationCode + "\n\n" +
                            "Dziękujemy za skorzystanie z naszego serwisu.\n\n" +
                            "Pozdrawiamy\n" +
                            "Zespół iCar."
            );

            Transport.send(message);
            System.out.println("EMAIL SENT ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
