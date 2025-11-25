package com.example.common.mail;

import jakarta.annotation.Nonnull;
import org.springframework.context.ApplicationEvent;

public final class SendEmailCommand extends ApplicationEvent {

    private final String recipient;
    private final EmailType type;

    public SendEmailCommand(@Nonnull final Object source, @Nonnull final String recipient, @Nonnull final EmailType type) {
        super(source);
        this.recipient = recipient;
        this.type = type;
    }

    public String getRecipient() {
        return recipient;
    }

    public EmailType getType() {
        return type;
    }
}
