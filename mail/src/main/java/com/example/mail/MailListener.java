package com.example.mail;

import com.example.common.mail.EmailType;
import com.example.common.mail.SendEmailCommand;
import com.example.mail.base.AbstractMailListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
class MailListener extends AbstractMailListener implements ApplicationListener<SendEmailCommand> {

    private static final Logger LOG = LoggerFactory.getLogger(MailListener.class);

    @Async
    @Override
    public void onApplicationEvent(final SendEmailCommand command) {
        LOG.debug("About to process {}, recipient={}, type={}", command.getClass().getSimpleName(), command.getRecipient(), command.getType());

        if (EmailType.WELCOME == command.getType()) {
            sendEmail(command.getRecipient(), "Welcome", "Hello");
        }
    }
}
