package com.mail.services;

import com.mail.models.User;
import com.mail.models.Email;
import com.mail.repository.MailRepository;
import java.util.List;
import java.util.Optional;

public class MailService {
    private MailRepository mailRepository;
    
    public MailService() {
        this.mailRepository = new MailRepository();
    }
    
    public boolean createUser(User user) {
        return mailRepository.saveUser(user);
    }
    
    public boolean sendEmail(Email email) {
        return mailRepository.saveEmail(email);
    }
    
    public List<Email> getInbox(String userEmail) {
        return mailRepository.getInbox(userEmail);
    }
    
    public List<Email> getSentEmails(String userEmail) {
        return mailRepository.getSentEmails(userEmail);
    }
    
    public boolean deleteEmail(String emailId) {
        Optional<Email> email = mailRepository.findEmailById(emailId);
        if (email.isPresent()) {
            email.get().markAsDeleted();
            return mailRepository.updateEmail(email.get());
        }
        return false;
    }
    
    public List<Email> searchEmails(String userEmail, String searchTerm) {
        return mailRepository.searchEmails(userEmail, searchTerm);
    }
    
    public List<User> getAllUsers() {
        return mailRepository.getAllUsers();
    }
    
    public List<Email> getAllEmails() {
        return mailRepository.getAllEmails();
    }
}
