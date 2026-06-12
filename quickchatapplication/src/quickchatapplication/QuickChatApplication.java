/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quickchatapplication;

import java.util.Scanner;
import java.util.List;

/**
 * Student number: ST10508144
 * Student full name: Reneilwe Jessica Mothelesi
 * Module name: PROGRAMMING A
 * Module code: PROG5121
 * Assessment: POE PART 1, PART 2 & PART 3
 */
public class QuickChatApplication {

    private static Scanner scan = new Scanner(System.in);
    private static Login login = null;
    private static User registeredUser = null;
    private static int totalMessagesToSend = 0;
    
    public static void main(String[] args) {
        System.out.println("*****************************************************");
        System.out.println("\t QuickChat Application - Login and Registration");
        System.out.println("*****************************************************");
        
        // NO TEST DATA - Production application starts empty
        // Users must register and create their own messages
        
        boolean exit = false;
        
        while (!exit) {
            displayMainMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    storedMessagesMenu();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
        
        scan.close();
    }
    
    private static int getUserChoice() {
        try {
            return Integer.parseInt(scan.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private static int getPositiveInteger() {
        try {
            int number = Integer.parseInt(scan.nextLine());
            return number > 0 ? number : 1;
        } catch (NumberFormatException e) {
            return 1;
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Register New Account");
        System.out.println("2. Login to Existing Account");
        System.out.println("3. Stored Messages Menu");
        System.out.println("4. Exit Application");
        System.out.print("Enter your choice (1-4): ");
    }
    
    private static void registerUser() {
        System.out.println("\n========== USER REGISTRATION ==========");
        
        System.out.print("Enter your first name: ");
        String firstName = scan.nextLine();
        
        System.out.print("Enter your last name: ");
        String lastName = scan.nextLine();
        
        login = new Login(firstName, lastName);
        
        System.out.print("Create username (must contain '_' and be no more than 5 characters): ");
        String username = scan.nextLine();
        
        System.out.print("Create password (at least 8 characters, 1 capital letter, 1 number, 1 special character): ");
        String password = scan.nextLine();
        
        System.out.print("Enter cellphone number (format: +27 followed by 9 digits, e.g., +27821234567): ");
        String cellPhone = scan.nextLine();
        
        String registrationResult = login.registerUser(username, password, cellPhone);
        
        System.out.println("\nRegistration Result:");
        System.out.println(registrationResult);
        
        if (registrationResult.equals("User registered successfully.")) {
            registeredUser = new User(firstName, lastName, cellPhone, password, username);
            System.out.println("Account created successfully! You can now login.");
        }
    }
    
    private static void loginUser() {
        if (login == null || registeredUser == null) {
            System.out.println("\nNo registered user found. Please register first.");
            return;
        }
        
        System.out.println("\n========== USER LOGIN ==========");
        System.out.print("Enter username: ");
        String username = scan.nextLine();
        
        System.out.print("Enter password: ");
        String password = scan.nextLine();
        
        String loginStatus = login.returnLoginStatus(username, password);
        
        System.out.println("\nLogin Result:");
        System.out.println(loginStatus);
        
        if (login.loginUser(username, password)) {
            System.out.println("\n========== USER DETAILS ==========");
            System.out.println("First Name: " + registeredUser.getFirstName());
            System.out.println("Last Name: " + registeredUser.getLastName());
            System.out.println("Username: " + registeredUser.getUsername());
            System.out.println("Cell Phone: " + registeredUser.getCellPhoneNumber());
            System.out.println("==================================");
            
            launchQuickChat();
        }
    }
    
    private static void launchQuickChat() {
        System.out.println("\n=====================================================");
        System.out.println("           Welcome to QuickChat, " + registeredUser.getFirstName() + "!");
        System.out.println("=====================================================");
        
        System.out.print("How many messages would you like to send today? ");
        totalMessagesToSend = getPositiveInteger();
        System.out.println("You can send " + totalMessagesToSend + " message(s).\n");
        
        boolean quitChat = false;
        while (!quitChat) {
            displayQuickChatMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    sendMessages();
                    break;
                case 2:
                    showRecentMessages();
                    break;
                case 3:
                    quitChat = true;
                    System.out.println("\nReturning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayQuickChatMenu() {
        System.out.println("\n========== QUICKCHAT MENU ==========");
        System.out.println("1. Send Messages");
        System.out.println("2. Show recently sent messages");
        System.out.println("3. Quit to Main Menu");
        System.out.print("Enter your choice (1-3): ");
    }
    
    private static void sendMessages() {
        System.out.println("\n========== SEND MESSAGES ==========");
        System.out.println("You have " + totalMessagesToSend + " message(s) to send.\n");
        
        int messagesCreated = 0;
        
        while (messagesCreated < totalMessagesToSend) {
            System.out.println("\n--- Message " + (messagesCreated + 1) + " of " + totalMessagesToSend + " ---");
            
            String recipient = "";
            String messageText = "";
            boolean validInput = false;
            
            // Validate recipient
            while (!validInput) {
                System.out.print("Enter recipient cell number (+27XXXXXXXXX): ");
                recipient = scan.nextLine();
                if (Login.checkCellPhoneNumber(recipient)) {
                    validInput = true;
                } else {
                    System.out.println("Invalid format! Please use +27 followed by 9 digits (e.g., +27721234567)");
                }
            }
            
            validInput = false;
            
            // Validate message length
            while (!validInput) {
                System.out.print("Enter your message (max 250 characters): ");
                messageText = scan.nextLine();
                if (messageText.length() <= 250) {
                    validInput = true;
                } else {
                    int excess = messageText.length() - 250;
                    System.out.println("Message exceeds 250 characters by " + excess + ". Please shorten it.");
                }
            }
            
            // Create message object with sender information
            Message message = new Message(recipient, messageText, registeredUser.getCellPhoneNumber());
            
            // Ask user what to do with the message
            String actionResult = message.sentMessage();
            System.out.println(actionResult);
            
            // Display message details if sent or stored
            if (message.getStatus().equals("sent")) {
                System.out.println("\n--- Message Sent Successfully ---");
                System.out.println(message.displayMessageDetails());
            } else if (message.getStatus().equals("stored")) {
                System.out.println("\n--- Message Stored ---");
                System.out.println("Message ID: " + message.getMessageID());
                System.out.println("Recipient: " + message.getRecipient());
            } else {
                System.out.println("\n--- Message Discarded ---");
            }
            
            messagesCreated++;
            System.out.println("\nProgress: " + messagesCreated + "/" + totalMessagesToSend + " messages processed.");
        }
        
        System.out.println("\n=====================================================");
        System.out.println("SUMMARY: Total messages sent: " + Message.returnTotalMessages());
        System.out.println("=====================================================");
    }
    
    private static void showRecentMessages() {
        System.out.println("\n========== RECENT MESSAGES ==========");
        String sentMessages = Message.printSentMessages();
        System.out.println(sentMessages);
        
        System.out.println("\nWould you like to view stored messages from JSON? (y/n): ");
        String response = scan.nextLine();
        if (response.equalsIgnoreCase("y")) {
            Message.loadAndDisplayStoredMessages();
        }
    }
    
    // ==================== PART 3: STORED MESSAGES MENU ====================
    
    private static void storedMessagesMenu() {
        boolean backToMain = false;
        
        while (!backToMain) {
            System.out.println("\n========== STORED MESSAGES MENU ==========");
            System.out.println("1. Display sender and recipient of all stored messages");
            System.out.println("2. Display the longest stored message");
            System.out.println("3. Search for a message ID (display recipient and message)");
            System.out.println("4. Search for all messages for a particular recipient");
            System.out.println("5. Delete a message using message hash");
            System.out.println("6. Display full report of all stored messages");
            System.out.println("7. Return to Main Menu");
            System.out.print("Enter your choice (1-7): ");
            
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    displaySenderAndRecipient();
                    break;
                case 2:
                    displayLongestStoredMessage();
                    break;
                case 3:
                    searchMessageByID();
                    break;
                case 4:
                    searchMessagesByRecipient();
                    break;
                case 5:
                    deleteMessageByHash();
                    break;
                case 6:
                    displayFullReport();
                    break;
                case 7:
                    backToMain = true;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-7.");
            }
        }
    }
    
    private static void displaySenderAndRecipient() {
        System.out.println("\n========== SENDER AND RECIPIENT OF STORED MESSAGES ==========");
        List<Message> storedMessages = Message.getStoredMessagesFromJSON();
        
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        
        System.out.printf("%-20s %-20s %s\n", "Sender", "Recipient", "Status");
        System.out.println("----------------------------------------------------------------");
        for (Message msg : storedMessages) {
            System.out.printf("%-20s %-20s %s\n", 
                msg.getSender(), 
                msg.getRecipient(),
                msg.getStatus());
        }
    }
    
    private static void displayLongestStoredMessage() {
        System.out.println("\n========== LONGEST STORED MESSAGE ==========");
        Message longest = Message.findLongestStoredMessage();
        
        if (longest == null) {
            System.out.println("No stored messages found.");
            return;
        }
        
        System.out.println("Message ID: " + longest.getMessageID());
        System.out.println("Message Hash: " + longest.getMessageHash());
        System.out.println("Sender: " + longest.getSender());
        System.out.println("Recipient: " + longest.getRecipient());
        System.out.println("Message Length: " + longest.getMessageContent().length() + " characters");
        System.out.println("Message Content: " + longest.getMessageContent());
    }
    
    private static void searchMessageByID() {
        System.out.println("\n========== SEARCH MESSAGE BY ID ==========");
        System.out.print("Enter Message ID to search: ");
        String searchID = scan.nextLine();
        
        Message found = Message.findMessageByID(searchID);
        
        if (found == null) {
            System.out.println("No message found with ID: " + searchID);
        } else {
            System.out.println("\n--- Message Found ---");
            System.out.println("Recipient: " + found.getRecipient());
            System.out.println("Message: " + found.getMessageContent());
            System.out.println("Status: " + found.getStatus());
        }
    }
    
    private static void searchMessagesByRecipient() {
        System.out.println("\n========== SEARCH MESSAGES BY RECIPIENT ==========");
        System.out.print("Enter recipient cell number: ");
        String recipient = scan.nextLine();
        
        List<Message> found = Message.findMessagesByRecipient(recipient);
        
        if (found.isEmpty()) {
            System.out.println("No messages found for recipient: " + recipient);
        } else {
            System.out.println("\n--- Found " + found.size() + " message(s) ---");
            for (Message msg : found) {
                System.out.println("\nMessage ID: " + msg.getMessageID());
                System.out.println("Message: " + msg.getMessageContent());
                System.out.println("Status: " + msg.getStatus());
                System.out.println("-----------------------------------");
            }
        }
    }
    
    private static void deleteMessageByHash() {
        System.out.println("\n========== DELETE MESSAGE BY HASH ==========");
        System.out.print("Enter Message Hash to delete: ");
        String hash = scan.nextLine();
        
        boolean deleted = Message.deleteMessageByHash(hash);
        
        if (deleted) {
            System.out.println("Message successfully deleted.");
        } else {
            System.out.println("No message found with hash: " + hash);
        }
    }
    
    private static void displayFullReport() {
        System.out.println("\n========== FULL MESSAGE REPORT ==========");
        String report = Message.generateFullReport();
        System.out.println(report);
    }
}