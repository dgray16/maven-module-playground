package com.example.mail.base;

import jakarta.annotation.Nonnull;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

public abstract class AbstractMailListener {

    private static final Logger LOG = LoggerFactory.getLogger(AbstractMailListener.class);

    @Inject
    private JavaMailSender mailSender;

    protected void sendEmail(@Nonnull final String recipient, @Nonnull final String subject, @Nonnull final String body) {
        mailSender.send(mm -> {
            MimeMessageHelper helper = new MimeMessageHelper(mm);
            helper.setTo(recipient);
            helper.setSubject(subject);
            helper.setText(body);
            helper.setFrom("system@test.com");
        });
        LOG.debug("Email sent to={}", recipient);
    }

}
