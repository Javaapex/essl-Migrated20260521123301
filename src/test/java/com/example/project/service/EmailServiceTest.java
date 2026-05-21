```java
package com.example.project.service;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    public void setup() {
        when(mailSender.createMimeMessage()).thenReturn(new MimeMessage());
        when(mailSender.send(any(MimeMessage.class))).thenReturn(true);
    }

    @Test
    public void testSendHtmlEmail_NoBcc() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = {"ccRecipient1@example.com", "ccRecipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verifyMailSender(to, cc, null, subject, htmlContent);
    }

    @Test
    public void testSendHtmlEmail_WithBcc() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = {"ccRecipient1@example.com", "ccRecipient2@example.com"};
        String[] bcc = {"bccRecipient1@example.com", "bccRecipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        verifyMailSender(to, cc, bcc, subject, htmlContent);
    }

    @Test
    public void testSendHtmlEmail_NullTo() throws MessagingException {
        // Arrange
        String[] to = null;
        String[] cc = {"ccRecipient1@example.com", "ccRecipient2@example.com"};
        String[] bcc = {"bccRecipient1@example.com", "bccRecipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_EmptyTo() throws MessagingException {
        // Arrange
        String[] to = {};
        String[] cc = {"ccRecipient1@example.com", "ccRecipient2@example.com"};
        String[] bcc = {"bccRecipient1@example.com", "bccRecipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_NullCc() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = null;
        String[] bcc = {"bccRecipient1@example.com", "bccRecipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_EmptyCc() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = {};
        String[] bcc = {"bccRecipient1@example.com", "bccRecipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_NullBcc() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = {"ccRecipient1@example.com", "ccRecipient2@example.com"};
        String[] bcc = null;
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_EmptyBcc() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = {"ccRecipient1@example.com", "ccRecipient2@example.com"};
        String[] bcc = {};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    private void verifyMailSender(String[] to, String[] cc, String[] bcc, String subject, String htmlContent) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        if (cc != null && cc.length > 0) {
            helper.setCc(cc);
        }
        if (bcc != null && bcc.length > 0) {
            helper.setBcc(bcc);
        }
        helper.setSubject(subject);
        helper.setText(htmlContent, true);

        mailSender.send(message);
    }
}
```