package com.example;

import javafx.event.Event;
import javafx.event.EventType;

// Activity 4: my own event type, fired when someone logs in successfully
public class LoginSuccessEvent extends Event {

    public static final EventType<LoginSuccessEvent> LOGIN_SUCCESS =
            new EventType<>(Event.ANY, "LOGIN_SUCCESS");

    private final String username;

    public LoginSuccessEvent(String username) {
        super(LOGIN_SUCCESS);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
