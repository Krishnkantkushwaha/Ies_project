package ies.adminApi.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailUtils {
	
	@Autowired
	private JavaMailSender mailSender;

	public boolean sendEmail(String subject,String body, String to) {
		
		try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);

            return true;

        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
            return false;
        }
		
	}
}
