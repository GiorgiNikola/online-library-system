package com.library.observer;

public class EmailService implements Observer {
    private String email;

    public EmailService(String email) {
        this.email = email;
    }

    @Override
    public void update(String event) {
        System.out.println("[EMAIL to " + email + "]: " + event);
    }
}
