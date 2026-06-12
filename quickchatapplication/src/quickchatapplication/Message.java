/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchatapplication;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.Scanner;
import org.json.JSONObject;
import org.json.JSONArray;
import org.json.JSONException;

/**
 * Student number: ST10508144
 * Student full name: Reneilwe Jessica Mothelesi
 * Module name: PROGRAMMING A
 * Module code: PROG5121
 * Assessment: POE PART 1, PART 2 & PART 3
 */
public class Message {
    
    // Instance Fields
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String sender;
    private String messageContent;
    private String messageHash;
    private String status;
    
    // Static Fields - Arrays for Part 3
    private static int totalMessagesSent = 0;
    private static int nextMessageNumber = 1;
    private static List<Message> allMessages = new ArrayList<>();
    private static List<Message> sentMessages = new ArrayList<>();
    private static List<Message> disregardedMessages = new ArrayList<>();
    private static List<Message> storedMessagesFromJSON = new ArrayList<>();
    private static List<String> messageHashes = new ArrayList<>();
    private static List<String> messageIDs = new ArrayList<>();
    
    private static final String JSON_FILE_PATH = "messages.json";
    private static Scanner scanner = new Scanner(System.in);
    
    // Constructor
    public Message(String recipient, String messageContent, String sender) {
        this.messageID = generateMessageID();
        this.messageNumber = nextMessageNumber++;
        this.recipient = recipient;
        this.sender = sender;
        this.messageContent = messageContent;
        this.status = "pending";
        this.messageHash = createMessageHash();
        allMessages.add(this);
        
        // Add to hash and ID arrays
        messageHashes.add(this.messageHash);
        messageIDs.add(this.messageID);
    }
    
    // Validation Methods
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }
    
    public String checkRecipientCell() {
        if (Login.checkCellPhoneNumber(recipient)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted.";
        }
    }
    
    public String validateMessageLength() {
        if (messageContent.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageContent.length() - 250;
            return "Message exceeds 250 characters by " + excess;
        }
    }
    
    // Hash Generation
    public String createMessageHash() {
        String firstTwoDigits = messageID.substring(0, 2);
        String msgNumber = String.valueOf(messageNumber);
        
        String[] words = messageContent.trim().split("\\s+");
        String firstWord = "";
        String lastWord = "";
        
        if (words.length > 0) {
            firstWord = words[0].toUpperCase();
            lastWord = words[words.length - 1].toUpperCase();
        }
        
        lastWord = lastWord.replaceAll("[^A-Z]", "");
        
        return firstTwoDigits + ":" + msgNumber + ":" + firstWord + lastWord;
    }
    
    // Message Action Method
    public String sentMessage() {
        System.out.println("\n--- Message Options ---");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message to send later");
        System.out.print("Enter your choice (1-3): ");
        
        int choice = 0;
        String input = scanner.nextLine();
        if (input.matches("\\d+")) {
            choice = Integer.parseInt(input);
        }
        
        switch (choice) {
            case 1:
                status = "sent";
                totalMessagesSent++;
                sentMessages.add(this);
                storeMessage();
                return "✓ Message successfully sent.";
                
            case 2:
                status = "disregarded";
                disregardedMessages.add(this);
                return "✗ Message disregarded.";
                
            case 3:
                status = "stored";
                storedMessagesFromJSON.add(this);
                storeMessage();
                return "✓ Message successfully stored.";
                
            default:
                return "Invalid choice. Message not processed.";
        }
    }
    
    // Display Methods
    public static String printSentMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages have been sent yet.";
        }
        
        StringBuilder output = new StringBuilder();
        output.append("\n========== SENT MESSAGES ==========\n");
        
        for (Message msg : sentMessages) {
            output.append(msg.displayMessageDetails());
            output.append("\n-----------------------------------\n");
        }
        
        return output.toString();
    }
    
    public String displayMessageDetails() {
        StringBuilder details = new StringBuilder();
        details.append("Message ID: ").append(messageID).append("\n");
        details.append("Message Hash: ").append(messageHash).append("\n");
        details.append("Sender: ").append(sender).append("\n");
        details.append("Recipient: ").append(recipient).append("\n");
        details.append("Message: ").append(messageContent).append("\n");
        details.append("Status: ").append(status);
        return details.toString();
    }
    
    // JSON Storage Methods
    public void storeMessage() {
        try {
            JSONObject messageJSON = new JSONObject();
            messageJSON.put("messageID", messageID);
            messageJSON.put("messageNumber", messageNumber);
            messageJSON.put("sender", sender);
            messageJSON.put("recipient", recipient);
            messageJSON.put("messageContent", messageContent);
            messageJSON.put("messageHash", messageHash);
            messageJSON.put("status", status);
            
            JSONArray messagesArray = new JSONArray();
            File file = new File(JSON_FILE_PATH);
            
            if (file.exists()) {
                try (FileReader reader = new FileReader(file)) {
                    StringBuilder jsonContent = new StringBuilder();
                    int character;
                    while ((character = reader.read()) != -1) {
                        jsonContent.append((char) character);
                    }
                    if (jsonContent.length() > 0) {
                        messagesArray = new JSONArray(jsonContent.toString());
                    }
                }
            }
            
            messagesArray.put(messageJSON);
            
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(messagesArray.toString(4));
            }
            
        } catch (JSONException | IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
    
    public static void loadAndDisplayStoredMessages() {
        File file = new File(JSON_FILE_PATH);
        if (!file.exists()) {
            System.out.println("No stored messages file found.");
            return;
        }
        
        try (FileReader reader = new FileReader(file)) {
            StringBuilder jsonContent = new StringBuilder();
            int character;
            while ((character = reader.read()) != -1) {
                jsonContent.append((char) character);
            }
            
            if (jsonContent.length() > 0) {
                JSONArray messagesArray = new JSONArray(jsonContent.toString());
                System.out.println("\n========== STORED MESSAGES FROM JSON ==========");
                for (int i = 0; i < messagesArray.length(); i++) {
                    JSONObject msg = messagesArray.getJSONObject(i);
                    System.out.println("Message ID: " + msg.getString("messageID"));
                    
                    // Handle missing "sender" field gracefully for backward compatibility
                    String sender = msg.has("sender") ? msg.getString("sender") : "Unknown (legacy)";
                    System.out.println("Sender: " + sender);
                    
                    System.out.println("Recipient: " + msg.getString("recipient"));
                    System.out.println("Message: " + msg.getString("messageContent"));
                    System.out.println("Status: " + msg.getString("status"));
                    System.out.println("-----------------------------------");
                }
            }
        } catch (JSONException | IOException e) {
            System.out.println("Error loading messages: " + e.getMessage());
        }
    }
    
    // ==================== PART 3: ARRAY POPULATION METHODS ====================
    
    public static void addToSentMessages(Message msg) {
        sentMessages.add(msg);
        allMessages.add(msg);
        messageHashes.add(msg.messageHash);
        messageIDs.add(msg.messageID);
    }
    
    public static void addToStoredMessages(Message msg) {
        storedMessagesFromJSON.add(msg);
        allMessages.add(msg);
        messageHashes.add(msg.messageHash);
        messageIDs.add(msg.messageID);
    }
    
    public static void addToDisregardedMessages(Message msg) {
        disregardedMessages.add(msg);
        allMessages.add(msg);
    }
    
    public static void updateTotalMessagesSent(int count) {
        totalMessagesSent = count;
    }
    
    // ==================== PART 3: STORED MESSAGES MENU METHODS ====================
    
    public static List<Message> getStoredMessagesFromJSON() {
        // Also load from JSON file when requested
        loadStoredMessagesIntoArray();
        return storedMessagesFromJSON;
    }
    
    private static void loadStoredMessagesIntoArray() {
        File file = new File(JSON_FILE_PATH);
        if (!file.exists()) {
            return;
        }
        
        storedMessagesFromJSON.clear();
        
        try (FileReader reader = new FileReader(file)) {
            StringBuilder jsonContent = new StringBuilder();
            int character;
            while ((character = reader.read()) != -1) {
                jsonContent.append((char) character);
            }
            
            if (jsonContent.length() > 0) {
                JSONArray messagesArray = new JSONArray(jsonContent.toString());
                for (int i = 0; i < messagesArray.length(); i++) {
                    JSONObject msgJSON = messagesArray.getJSONObject(i);
                    
                    // Reconstruct message object from JSON
                    String msgID = msgJSON.getString("messageID");
                    int msgNumber = msgJSON.getInt("messageNumber");
                    String sender = msgJSON.has("sender") ? msgJSON.getString("sender") : "Unknown";
                    String recipient = msgJSON.getString("recipient");
                    String content = msgJSON.getString("messageContent");
                    String hash = msgJSON.getString("messageHash");
                    String status = msgJSON.getString("status");
                    
                    // Create message object (will generate new ID, so we need to set fields manually)
                    Message msg = new Message(recipient, content, sender);
                    msg.messageID = msgID;
                    msg.messageNumber = msgNumber;
                    msg.messageHash = hash;
                    msg.status = status;
                    
                    storedMessagesFromJSON.add(msg);
                    allMessages.add(msg);
                    messageHashes.add(hash);
                    messageIDs.add(msgID);
                }
            }
        } catch (JSONException | IOException e) {
            System.out.println("Error loading stored messages: " + e.getMessage());
        }
    }
    
    public static List<Message> getSentMessages() {
        return sentMessages;
    }
    
    public static List<Message> getDisregardedMessages() {
        return disregardedMessages;
    }
    
    public static List<String> getMessageHashes() {
        return messageHashes;
    }
    
    public static List<String> getMessageIDs() {
        return messageIDs;
    }
    
    public static Message findLongestStoredMessage() {
        if (storedMessagesFromJSON.isEmpty()) {
            return null;
        }
        
        Message longest = storedMessagesFromJSON.get(0);
        for (Message msg : storedMessagesFromJSON) {
            if (msg.getMessageContent().length() > longest.getMessageContent().length()) {
                longest = msg;
            }
        }
        return longest;
    }
    
    public static Message findMessageByID(String searchID) {
        for (Message msg : allMessages) {
            if (msg.getMessageID().equals(searchID)) {
                return msg;
            }
        }
        return null;
    }
    
    public static List<Message> findMessagesByRecipient(String recipientNumber) {
        List<Message> results = new ArrayList<>();
        for (Message msg : storedMessagesFromJSON) {
            if (msg.getRecipient().equals(recipientNumber)) {
                results.add(msg);
            }
        }
        return results;
    }
    
    public static boolean deleteMessageByHash(String hash) {
        for (int i = 0; i < storedMessagesFromJSON.size(); i++) {
            if (storedMessagesFromJSON.get(i).getMessageHash().equals(hash)) {
                storedMessagesFromJSON.remove(i);
                saveAllMessagesToJSON();
                return true;
            }
        }
        return false;
    }
    
    private static void saveAllMessagesToJSON() {
        try {
            JSONArray messagesArray = new JSONArray();
            for (Message msg : storedMessagesFromJSON) {
                JSONObject messageJSON = new JSONObject();
                messageJSON.put("messageID", msg.messageID);
                messageJSON.put("messageNumber", msg.messageNumber);
                messageJSON.put("sender", msg.sender);
                messageJSON.put("recipient", msg.recipient);
                messageJSON.put("messageContent", msg.messageContent);
                messageJSON.put("messageHash", msg.messageHash);
                messageJSON.put("status", msg.status);
                messagesArray.put(messageJSON);
            }
            
            try (FileWriter writer = new FileWriter(JSON_FILE_PATH)) {
                writer.write(messagesArray.toString(4));
            }
        } catch (JSONException | IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }
    
    public static String generateFullReport() {
        StringBuilder report = new StringBuilder();
        report.append(String.format("%-20s %-20s %-20s %-15s %s\n", 
            "Message Hash", "Sender", "Recipient", "Status", "Message"));
        report.append("================================================================================\n");
        
        for (Message msg : allMessages) {
            String messagePreview = msg.messageContent.length() > 30 ? 
                msg.messageContent.substring(0, 27) + "..." : msg.messageContent;
            report.append(String.format("%-20s %-20s %-20s %-15s %s\n",
                msg.messageHash.length() > 18 ? msg.messageHash.substring(0, 17) : msg.messageHash,
                msg.sender,
                msg.recipient,
                msg.status,
                messagePreview));
        }
        
        return report.toString();
    }
    
    // ID Generation
    private static String generateMessageID() {
        Random rand = new Random();
        StringBuilder id;
        boolean isUnique;
        
        do {
            isUnique = true;
            id = new StringBuilder();
            long randomNum = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
            id.append(randomNum);
            
            for (Message msg : allMessages) {
                if (msg.getMessageID().equals(id.toString())) {
                    isUnique = false;
                    break;
                }
            }
        } while (!isUnique);
        
        return id.toString();
    }
    
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    public static void resetCounters() {
        totalMessagesSent = 0;
        nextMessageNumber = 1;
        allMessages.clear();
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessagesFromJSON.clear();
        messageHashes.clear();
        messageIDs.clear();
    }
    
    public void setStatusDirect(String status) {
        this.status = status;
    }
    
    // Getters
    public String getMessageID() {
        return messageID;
    }
    
    public int getMessageNumber() {
        return messageNumber;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public String getSender() {
        return sender;
    }
    
    public String getMessageContent() {
        return messageContent;
    }
    
    public String getMessageHash() {
        return messageHash;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public static List<Message> getAllMessages() {
        return allMessages;
    }
}