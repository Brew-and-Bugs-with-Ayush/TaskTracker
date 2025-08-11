package com.ayush.tasktracker.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    @Autowired
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendLoginEmail(String toEmail, String username) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(toEmail);
            message.setSubject("Login Confirmation - TaskTracker");
            message.setText("Hi " + username + ",\n\nYou've successfully logged in to TaskTracker!");

            mailSender.send(message);
            log.info("Login confirmation email sent to {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send login email to {}: {}", toEmail, e.getMessage());
        }
    }
}

