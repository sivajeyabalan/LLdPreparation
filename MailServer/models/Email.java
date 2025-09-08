package com.mail.models;

import java.time.LocalDateTime;

public class Email {
    private String emailId;
    private String from;
    private String to;
    private String subject;
    private String message;
    private LocalDateTime timestamp;
    private boolean isRead;
    private boolean isDeleted;
    
    public Email(String from, String to, String subject, String message) {
        this.emailId = generateEmailId();
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.isRead = false;
        this.isDeleted = false;
    }
    
    private String generateEmailId() {
        return "EMAIL" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getEmailId() {
        return emailId;
    }
    
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
    
    public String getFrom() {
        return from;
    }
    
    public void setFrom(String from) {
        this.from = from;
    }
    
    public String getTo() {
        return to;
    }
    
    public void setTo(String to) {
        this.to = to;
    }
    
    public String getSubject() {
        return subject;
    }
    
    public void setSubject(String subject) {
        this.subject = subject;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public boolean isRead() {
        return isRead;
    }
    
    public void setRead(boolean read) {
        isRead = read;
    }
    
    public boolean isDeleted() {
        return isDeleted;
    }
    
    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
    
    public void markAsRead() {
        this.isRead = true;
    }
    
    public void markAsDeleted() {
        this.isDeleted = true;
    }
    
    @Override
    public String toString() {
        return "Email{" +
                "emailId='" + emailId + '\'' +
                ", from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", subject='" + subject + '\'' +
                ", timestamp=" + timestamp +
                ", isRead=" + isRead +
                '}';
    }
}
