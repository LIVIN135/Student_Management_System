package com.student.management.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEnrollmentMail(String toEmail, String studentName, String courseName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Course Enrollment Confirmation");
        message.setText(
            "Hello " + studentName + ",\n\n" +
            "You have been successfully enrolled in the course: " + courseName + ".\n\n" +
            "Regards,\nHappy Learning Team"
        );

        mailSender.send(message);
    }
}
