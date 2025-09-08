package com.mail;

import com.mail.services.MailService;
import com.mail.models.Email;
import com.mail.models.User;
import java.util.Scanner;

public class Main {
    private static MailService mailService = new MailService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Mail Server System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    createUser();
                    break;
                case 2:
                    sendEmail();
                    break;
                case 3:
                    viewInbox();
                    break;
                case 4:
                    viewSentEmails();
                    break;
                case 5:
                    deleteEmail();
                    break;
                case 6:
                    searchEmails();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n1. Create User");
        System.out.println("2. Send Email");
        System.out.println("3. View Inbox");
        System.out.println("4. View Sent Emails");
        System.out.println("5. Delete Email");
        System.out.println("6. Search Emails");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void createUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter email address: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        User user = new User(username, email, password);
        boolean success = mailService.createUser(user);
        
        if (success) {
            System.out.println("User created successfully!");
        } else {
            System.out.println("Failed to create user.");
        }
    }
    
    private static void sendEmail() {
        System.out.print("Enter sender email: ");
        String from = scanner.nextLine();
        System.out.print("Enter recipient email: ");
        String to = scanner.nextLine();
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine();
        System.out.print("Enter message: ");
        String message = scanner.nextLine();
        
        Email email = new Email(from, to, subject, message);
        boolean success = mailService.sendEmail(email);
        
        if (success) {
            System.out.println("Email sent successfully!");
        } else {
            System.out.println("Failed to send email.");
        }
    }
    
    private static void viewInbox() {
        System.out.print("Enter user email: ");
        String userEmail = scanner.nextLine();
        
        System.out.println("Inbox for " + userEmail + ":");
        mailService.getInbox(userEmail).forEach(System.out::println);
    }
    
    private static void viewSentEmails() {
        System.out.print("Enter user email: ");
        String userEmail = scanner.nextLine();
        
        System.out.println("Sent emails for " + userEmail + ":");
        mailService.getSentEmails(userEmail).forEach(System.out::println);
    }
    
    private static void deleteEmail() {
        System.out.print("Enter email ID: ");
        String emailId = scanner.nextLine();
        
        boolean success = mailService.deleteEmail(emailId);
        if (success) {
            System.out.println("Email deleted successfully!");
        } else {
            System.out.println("Failed to delete email.");
        }
    }
    
    private static void searchEmails() {
        System.out.print("Enter user email: ");
        String userEmail = scanner.nextLine();
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine();
        
        System.out.println("Search results:");
        mailService.searchEmails(userEmail, searchTerm).forEach(System.out::println);
    }
}
