package com.training.ducat.util;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

class SendEmail {
    public static void main(String[] args) {
        

        // SMTP Server Properties
       

        // Get the Session object
        

        
    }
}


 class ReadEmail {
    public static void main(String[] args) {
        final String email = "your_email@gmail.com";
        final String password = "your_app_password";

        // Set IMAP properties
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");

        try {
            // Get the session
            Session session = Session.getDefaultInstance(props, null);

            // Connect to the store
            Store store = session.getStore("imaps");
            store.connect("imap.gmail.com", email, password);

            // Open inbox folder
            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            // Fetch messages
            Message[] messages = inbox.getMessages();
            System.out.println("Total messages: " + messages.length);

            // Print last 5 emails
            for (int i = messages.length - 1; i >= messages.length - 5; i--) {
                Message msg = messages[i];
                System.out.println("---------------------------------");
                System.out.println("Subject: " + msg.getSubject());
                System.out.println("From: " + msg.getFrom()[0]);
            }

            inbox.close(false);
            store.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class JavaMailApi
{
	final static String senderEmail ;
    final static String senderPassword;
    private static final Properties props;
    private static final Session session;
    static {
    	senderEmail=PropertyLoader.getProperty("gmail.sender");
    	senderPassword=PropertyLoader.getProperty("gmail.password");
    	props = new Properties();
         props.put("mail.smtp.auth", "true");
         props.put("mail.smtp.starttls.enable", "true"); // TLS
         props.put("mail.smtp.host", "smtp.gmail.com");
         props.put("mail.smtp.port", "587");
    	session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });
    }

	public static boolean sendMail(String toEmail,String subject,String body)
	{
		try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(body, "text/html; charset=UTF-8");
            Transport.send(message);
            System.out.println("✅ Email sent successfully to "+toEmail);
            return true;

        } catch (MessagingException e) {
            e.printStackTrace();
        }
		return false;
	}
}
