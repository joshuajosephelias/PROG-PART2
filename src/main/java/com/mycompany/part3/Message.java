package com.mycompany.part3;

import java.util.Random;

/**
 * Object container holding data attributes and rules for individual messages.
 */
public class Message {
    private String messageId;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;
    private String statusFlag; // Can be "Sent", "Stored", or "Disregard"

    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageId = generateRandomMessageID();
        this.messageHash = createMessageHash();
        this.statusFlag = "Disregard"; // Safe fallback state
    }

    /**
     * Generates a random 10-digit numeric ID.
     */
    private String generateRandomMessageID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public boolean checkMessageID() {
        return this.messageId != null && this.messageId.length() == 10;
    }

    /**
     * Validates if recipient text meets criteria.
     */
    public String checkRecipientCell() {
        if (this.recipient != null && this.recipient.startsWith("+") && this.recipient.length() >= 10) {
            return "Phone number format is valid.";
        }
        return "Invalid phone number format. It must start with '+' and have at least 10 characters.";
    }

    /**
     * Generates uppercase tracking hash signatures:
     * Format -> First 2 numbers of Message ID : message number : first word + last word
     */
    public String createMessageHash() {
        String firstTwoId = (this.messageId != null && this.messageId.length() >= 2) ? this.messageId.substring(0, 2) : "00";
        
        // Remove non-alphabetic elements to locate clean text parameters
        String cleanText = this.messageText.replaceAll("[^a-zA-Z ]", "").trim();
        if (cleanText.isEmpty()) {
            return (firstTwoId + ":" + this.messageNumber + ":NOMESSAGE").toUpperCase();
        }
        
        String[] words = cleanText.split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        String rawHash = firstTwoId + ":" + this.messageNumber + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    }

    /**
     * Sets status codes using input menu integers.
     */
    public String sentMessage(int choice) {
        switch (choice) {
            case 1:
                this.statusFlag = "Sent";
                return "Message status updated to: Sent.";
            case 2:
                this.statusFlag = "Disregard";
                return "Message status updated to: Disregarded.";
            case 3:
                this.statusFlag = "Stored";
                return "Message status updated to: Stored.";
            default:
                this.statusFlag = "Disregard";
                return "Invalid option selected. Message marked as Disregarded.";
        }
    }

    // Getters and Setters
    public String getMessageId() { return messageId; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getStatusFlag() { return statusFlag; }
    public void setStatusFlag(String statusFlag) { this.statusFlag = statusFlag; }
}