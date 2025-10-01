package org.example.Entity;

import java.time.LocalDateTime;

public class Log {
    LocalDateTime timestamp;
    Level logLevel;
    String message;

    public Log(LocalDateTime timestamp,
               Level logLevel,
               String message) {
        this.timestamp = timestamp;
        this.logLevel = logLevel;
        this.message = message;
    }

    public Level getLogLevel() {
        return logLevel;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }
}
