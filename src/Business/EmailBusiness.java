package Business;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.Properties;

public class EmailBusiness {

    protected final String senderEmail = "ProgettoPIS1234@outlook.com"; //change email address
    protected final String senderPassword = "Password1234!"; //change password
    private final String emailSMTPserver = "m.outlook.com";
    private final String emailServerPort = "587";

    protected String pathname;
    protected String receiverEmail;
    protected static String emailSubject;
    protected static String emailBody;
    protected Session session;
    protected Properties props;

    public EmailBusiness(String receiverEmail, String subject, String body) {
        //receiver email
        this.receiverEmail = receiverEmail;
        //subject
        this.emailSubject = subject;
        //body
        this.emailBody = body;

        props = new Properties();

        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.port", emailServerPort);
        props.put("mail.smtp.host", emailSMTPserver);
        props.put("mail.smtp.auth", "true");

        session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail,senderPassword);
            }
        });

    }

    public EmailBusiness(String receiverEmail, String subject, String body, String pathname) {
        //receiver email
        this.receiverEmail = receiverEmail;
        //subject
        this.emailSubject = subject;
        //body
        this.emailBody = body;

        this.pathname = pathname;

        props = new Properties();

        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.port", emailServerPort);
        props.put("mail.smtp.host", emailSMTPserver);
        props.put("mail.smtp.auth", "true");

        session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail,senderPassword);
            }
        });

    }

    public void sendEmail() {

        MimeMessage msg = new MimeMessage(session);
        try {
            msg.setFrom(new InternetAddress(senderEmail));
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(receiverEmail));
            msg.setSubject(emailSubject);

            Multipart emailContent = new MimeMultipart();

            //Text body part
            MimeBodyPart textBodyPart = new MimeBodyPart();
            textBodyPart.setText(emailBody);

            //Attach body parts
            emailContent.addBodyPart(textBodyPart);

            //Attach multipart to message
            msg.setContent(emailContent);

            Transport.send(msg);
            JOptionPane.showMessageDialog(null, "Sent email");
            System.out.println("Sent message");
        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Message not sent");
        }
    }

    public void sendEmailAttachment() {

        MimeMessage msg = new MimeMessage(session);
        try {
            msg.setFrom(new InternetAddress(senderEmail));
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(receiverEmail));
            msg.setSubject(emailSubject);

            Multipart emailContent = new MimeMultipart();

            //Text body part
            MimeBodyPart textBodyPart = new MimeBodyPart();
            textBodyPart.setText(emailBody);

            //Attachment body part.
            MimeBodyPart Attachment = new MimeBodyPart();
            Attachment.attachFile(new File(pathname));

            //Attach body parts
            emailContent.addBodyPart(textBodyPart);
            emailContent.addBodyPart(Attachment);

            //Attach multipart to message
            msg.setContent(emailContent);

            Transport.send(msg);
            JOptionPane.showMessageDialog(null, "Order sent via email");
            System.out.println("Sent message");
        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Message not sent");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}