package com.mail.repository;

import com.mail.models.User;
import com.mail.models.Email;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class MailRepository {
    private Map<String, User> users;
    private Map<String, Email> emails;
    
    public MailRepository() {
        this.users = new ConcurrentHashMap<>();
        this.emails = new ConcurrentHashMap<>();
    }
    
    public boolean saveUser(User user) {
        try {
            users.put(user.getUserId(), user);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public Optional<User> findUserByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
    
    public boolean saveEmail(Email email) {
        try {
            emails.put(email.getEmailId(), email);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Email> findEmailById(String emailId) {
        return Optional.ofNullable(emails.get(emailId));
    }
    
    public List<Email> getAllEmails() {
        return new ArrayList<>(emails.values());
    }
    
    public List<Email> getInbox(String userEmail) {
        return emails.values().stream()
                .filter(email -> email.getTo().equalsIgnoreCase(userEmail) && !email.isDeleted())
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .collect(Collectors.toList());
    }
    
    public List<Email> getSentEmails(String userEmail) {
        return emails.values().stream()
                .filter(email -> email.getFrom().equalsIgnoreCase(userEmail) && !email.isDeleted())
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .collect(Collectors.toList());
    }
    
    public List<Email> searchEmails(String userEmail, String searchTerm) {
        return emails.values().stream()
                .filter(email -> (email.getTo().equalsIgnoreCase(userEmail) || email.getFrom().equalsIgnoreCase(userEmail))
                        && !email.isDeleted()
                        && (email.getSubject().toLowerCase().contains(searchTerm.toLowerCase())
                        || email.getMessage().toLowerCase().contains(searchTerm.toLowerCase())))
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .collect(Collectors.toList());
    }
    
    public boolean updateEmail(Email email) {
        if (emails.containsKey(email.getEmailId())) {
            emails.put(email.getEmailId(), email);
            return true;
        }
        return false;
    }
}
