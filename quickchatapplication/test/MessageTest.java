/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import quickchatapplication.Message;

/**
 * Unit tests for Message class - QuickChat Application
 * Student: Reneilwe Jessica Mothelesi
 * Module: PROG5121 - POE PART 2 & PART 3
 */
public class MessageTest {
    
    private Message testMessage;
    
    public MessageTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
        System.out.println("========== STARTING MESSAGE TESTS ==========");
        Message.resetCounters();
    }
    
    @AfterAll
    public static void tearDownClass() {
        System.out.println("========== ALL TESTS COMPLETE ==========");
    }
    
    @BeforeEach
    public void setUp() {
        Message.resetCounters();
        loadTestDataForTests();
        testMessage = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?", "+27721234567");
    }
    
    private void loadTestDataForTests() {
        // Test Data Message 1 - Sent (Provided in assignment)
        Message m1 = new Message("+27834557896", "Did you get the cake?", "+27721234567");
        m1.setStatusDirect("sent");
        Message.addToSentMessages(m1);
        
        // Test Data Message 2 - Stored (Provided in assignment)
        Message m2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", "+27721234567");
        m2.setStatusDirect("stored");
        Message.addToStoredMessages(m2);
        
        // Test Data Message 3 - Disregarded (Provided in assignment)
        Message m3 = new Message("+27834484567", "Yohoooo, I am at your gate.", "+27721234567");
        m3.setStatusDirect("disregarded");
        Message.addToDisregardedMessages(m3);
        
        // Test Data Message 4 - Sent - Developer entry (Provided in assignment)
        Message m4 = new Message("0838884567", "It is dinner time!", "+27721234567");
        m4.setStatusDirect("sent");
        Message.addToSentMessages(m4);
        
        // Test Data Message 5 - Stored (Provided in assignment)
        Message m5 = new Message("+27838884567", "Ok, I am leaving without you.", "+27721234567");
        m5.setStatusDirect("stored");
        Message.addToStoredMessages(m5);
        
        // Update total messages sent count (Messages 1 and 4 are sent)
        Message.updateTotalMessagesSent(2);
    }
    
    @AfterEach
    public void tearDown() {
        testMessage = null;
    }

    // ==================== TEST 1: MESSAGE ID VALIDATION ====================
    
    @Test
    public void testCheckMessageID_Success() {
        System.out.println("✓ Testing: checkMessageID - Success case");
        assertTrue(testMessage.checkMessageID(), "Message ID should be <= 10 characters");
        assertTrue(testMessage.getMessageID().length() <= 10, 
                   "Message ID length: " + testMessage.getMessageID().length());
    }
    
    // ==================== TEST 2: MESSAGE LENGTH VALIDATION ====================
    
    @Test
    public void testValidateMessageLength_Success() {
        System.out.println("✓ Testing: validateMessageLength - Within 250 chars");
        Message shortMessage = new Message("+27718693002", "Hello, this is a short message.", "+27721234567");
        String result = shortMessage.validateMessageLength();
        assertEquals("Message ready to send.", result);
    }
    
    @Test
    public void testValidateMessageLength_Failure() {
        System.out.println("✓ Testing: validateMessageLength - Exceeds 250 chars");
        StringBuilder longText = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longText.append("a");
        }
        Message longMessage = new Message("+27718693002", longText.toString(), "+27721234567");
        String result = longMessage.validateMessageLength();
        assertTrue(result.contains("exceeds 250 characters by 10"), 
                   "Should show excess of 10 characters. Got: " + result);
    }
    
    // ==================== TEST 3: RECIPIENT CELL NUMBER VALIDATION ====================
    
    @Test
    public void testCheckRecipientCell_Valid() {
        System.out.println("✓ Testing: checkRecipientCell - Valid format");
        Message validMessage = new Message("+27718693002", "Test message", "+27721234567");
        String result = validMessage.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }
    
    @Test
    public void testCheckRecipientCell_Invalid_NoCountryCode() {
        System.out.println("✓ Testing: checkRecipientCell - Missing country code");
        Message invalidMessage = new Message("08575975889", "Test message", "+27721234567");
        String result = invalidMessage.checkRecipientCell();
        assertTrue(result.contains("incorrectly formatted"), 
                   "Should reject number without +27 code");
    }
    
    @Test
    public void testCheckRecipientCell_Invalid_TooLong() {
        System.out.println("✓ Testing: checkRecipientCell - Too many digits");
        Message invalidMessage = new Message("+27718693002999", "Test message", "+27721234567");
        String result = invalidMessage.checkRecipientCell();
        assertTrue(result.contains("incorrectly formatted"), 
                   "Should reject number with too many digits");
    }
    
    // ==================== TEST 4: MESSAGE HASH GENERATION ====================
    
    @Test
    public void testCreateMessageHash_WithTestData() {
        System.out.println("✓ Testing: createMessageHash - With test data");
        String hash = testMessage.getMessageHash();
        
        assertTrue(hash.matches("\\d{2}:\\d+:[A-Z]+[A-Z]+"), 
                   "Hash format incorrect. Got: " + hash);
        assertTrue(hash.contains("HI"), "Hash should contain 'HI' (first word). Got: " + hash);
        assertTrue(hash.contains("TONIGHT"), "Hash should contain 'TONIGHT' (last word). Got: " + hash);
        
        System.out.println("  Generated hash: " + hash);
    }
    
    @Test
    public void testCreateMessageHash_SecondTestCase() {
        System.out.println("✓ Testing: createMessageHash - Second test case");
        Message message = new Message("08575975889", "Hi Keegan, did you receive the payment?", "+27721234567");
        String hash = message.getMessageHash();
        
        assertTrue(hash.contains("HI"), "Hash should contain 'HI' (first word)");
        assertTrue(hash.contains("PAYMENT"), "Hash should contain 'PAYMENT' (last word)");
        
        System.out.println("  Generated hash: " + hash);
    }
    
    // ==================== TEST 5: MESSAGE ID GENERATION ====================
    
    @Test
    public void testMessageID_Generated() {
        System.out.println("✓ Testing: Message ID generation");
        Message message = new Message("+27718693002", "Test message", "+27721234567");
        String messageID = message.getMessageID();
        
        assertNotNull(messageID, "Message ID should not be null");
        assertEquals(10, messageID.length(), "Message ID should be exactly 10 digits");
        assertTrue(messageID.matches("\\d{10}"), "Message ID should contain only digits");
        
        System.out.println("  Generated Message ID: " + messageID);
    }
    
    @Test
    public void testMessageID_Unique() {
        System.out.println("✓ Testing: Message ID uniqueness");
        Message.resetCounters();
        Message msg1 = new Message("+27718693002", "First message", "+27721234567");
        Message msg2 = new Message("+27718693002", "Second message", "+27721234567");
        Message msg3 = new Message("+27718693002", "Third message", "+27721234567");
        
        assertNotEquals(msg1.getMessageID(), msg2.getMessageID());
        assertNotEquals(msg2.getMessageID(), msg3.getMessageID());
        assertNotEquals(msg1.getMessageID(), msg3.getMessageID());
    }
    
    // ==================== TEST 6: SENT MESSAGES ARRAY (PART 3) ====================
    
    @Test
    public void testSentMessagesArray() {
        System.out.println("✓ Testing: Sent Messages array contains expected test data");
        List<Message> sentMessages = Message.getSentMessages();
        
        assertEquals(2, sentMessages.size(), "Sent messages array should contain 2 messages");
        
        boolean hasCakeMessage = false;
        boolean hasDinnerMessage = false;
        
        for (Message msg : sentMessages) {
            if (msg.getMessageContent().equals("Did you get the cake?")) {
                hasCakeMessage = true;
            }
            if (msg.getMessageContent().equals("It is dinner time!")) {
                hasDinnerMessage = true;
            }
        }
        
        assertTrue(hasCakeMessage, "Sent messages should contain 'Did you get the cake?'");
        assertTrue(hasDinnerMessage, "Sent messages should contain 'It is dinner time!'");
    }
    
    // ==================== TEST 7: LONGEST MESSAGE (PART 3) ====================
    
    @Test
    public void testLongestMessage() {
        System.out.println("✓ Testing: System correctly identifies the longest message");
        Message longest = Message.findLongestStoredMessage();
        
        assertNotNull(longest, "Longest message should not be null");
        
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expectedLongest, longest.getMessageContent());
    }
    
    // ==================== TEST 8: SEARCH BY MESSAGE ID (PART 3) ====================
    
    @Test
    public void testSearchByMessageID() {
        System.out.println("✓ Testing: Search by message ID returns correct message");
        List<Message> sentMessages = Message.getSentMessages();
        Message targetMessage = null;
        
        for (Message msg : sentMessages) {
            if (msg.getMessageContent().equals("It is dinner time!")) {
                targetMessage = msg;
                break;
            }
        }
        
        assertNotNull(targetMessage, "Target message should exist");
        
        String messageID = targetMessage.getMessageID();
        Message found = Message.findMessageByID(messageID);
        
        assertNotNull(found, "Message should be found by its ID");
        assertEquals("It is dinner time!", found.getMessageContent());
        assertEquals("0838884567", found.getRecipient());
    }
    
    // ==================== TEST 9: SEARCH BY RECIPIENT (PART 3) ====================
    
    @Test
    public void testSearchByRecipient() {
        System.out.println("✓ Testing: Search by recipient returns all messages for that recipient");
        String targetRecipient = "+27838884567";
        List<Message> foundMessages = Message.findMessagesByRecipient(targetRecipient);
        
        assertEquals(2, foundMessages.size(), "Should find 2 messages for recipient " + targetRecipient);
        
        boolean hasLateMessage = false;
        boolean hasLeavingMessage = false;
        
        for (Message msg : foundMessages) {
            if (msg.getMessageContent().equals("Where are you? You are late! I have asked you to be on time.")) {
                hasLateMessage = true;
            }
            if (msg.getMessageContent().equals("Ok, I am leaving without you.")) {
                hasLeavingMessage = true;
            }
        }
        
        assertTrue(hasLateMessage, "Should find the 'late' message");
        assertTrue(hasLeavingMessage, "Should find the 'leaving' message");
    }
    
    // ==================== TEST 10: DELETE BY MESSAGE HASH (PART 3) ====================
    
    @Test
    public void testDeleteByMessageHash() {
        System.out.println("✓ Testing: Delete message by hash successfully removes message");
        List<Message> storedMessages = Message.getStoredMessagesFromJSON();
        Message targetMessage = null;
        
        for (Message msg : storedMessages) {
            if (msg.getMessageContent().equals("Where are you? You are late! I have asked you to be on time.")) {
                targetMessage = msg;
                break;
            }
        }
        
        assertNotNull(targetMessage, "Target message should exist");
        
        String hashToDelete = targetMessage.getMessageHash();
        int initialSize = Message.getStoredMessagesFromJSON().size();
        
        boolean deleted = Message.deleteMessageByHash(hashToDelete);
        
        assertTrue(deleted, "Delete operation should return true");
        
        int newSize = Message.getStoredMessagesFromJSON().size();
        assertEquals(initialSize - 1, newSize, "Message count should decrease by 1 after deletion");
    }
    
    // ==================== TEST 11: DISPLAY REPORT (PART 3) ====================
    
    @Test
    public void testDisplayReport() {
        System.out.println("✓ Testing: Display report contains all required information");
        String report = Message.generateFullReport();
        
        assertNotNull(report, "Report should not be null");
        assertTrue(report.length() > 100, "Report should contain substantial content");
        
        assertTrue(report.contains("Message Hash"), "Report should contain 'Message Hash' header");
        assertTrue(report.contains("Sender"), "Report should contain 'Sender' header");
        assertTrue(report.contains("Recipient"), "Report should contain 'Recipient' header");
        assertTrue(report.contains("Status"), "Report should contain 'Status' header");
        assertTrue(report.contains("Message"), "Report should contain 'Message' header");
    }
    
    // ==================== ADDITIONAL EDGE CASES ====================
    
    @Test
    public void testValidateMessageLength_Boundary() {
        System.out.println("✓ Testing: validateMessageLength - Exactly 250 chars");
        StringBuilder exactText = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            exactText.append("a");
        }
        Message boundaryMessage = new Message("+27718693002", exactText.toString(), "+27721234567");
        String result = boundaryMessage.validateMessageLength();
        assertEquals("Message ready to send.", result);
    }
    
    @Test
    public void testCreateMessageHash_SingleWord() {
        System.out.println("✓ Testing: createMessageHash - Single word message");
        Message singleWordMsg = new Message("+27718693002", "Hello", "+27721234567");
        String hash = singleWordMsg.getMessageHash();
        assertTrue(hash.contains("HELLOHELLO") || hash.contains("HELLO"));
        System.out.println("  Single word hash: " + hash);
    }
    
    @Test
    public void testAllArraysPopulated() {
        System.out.println("✓ Testing: All required arrays are properly populated");
        
        assertNotNull(Message.getSentMessages(), "Sent messages array should exist");
        assertTrue(Message.getSentMessages().size() >= 2, "Sent messages should have at least 2 messages");
        
        assertNotNull(Message.getStoredMessagesFromJSON(), "Stored messages array should exist");
        
        assertNotNull(Message.getDisregardedMessages(), "Disregarded messages array should exist");
        assertTrue(Message.getDisregardedMessages().size() >= 1, "Disregarded messages should have at least 1 message");
        
        assertNotNull(Message.getMessageHashes(), "Message hashes array should exist");
        assertTrue(Message.getMessageHashes().size() >= 5, "Message hashes should have at least 5 entries");
        
        assertNotNull(Message.getMessageIDs(), "Message IDs array should exist");
        assertTrue(Message.getMessageIDs().size() >= 5, "Message IDs should have at least 5 entries");
    }
}