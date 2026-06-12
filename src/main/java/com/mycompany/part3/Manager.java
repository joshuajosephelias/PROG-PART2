package com.mycompany.part3;

import java.util.ArrayList;

/**
 * Handles storage collections, operational search algorithms, and synchronization of parallel arrays.
 */
public class Manager {
    // Dynamic repository storage container
    private ArrayList<Message> allMessages = new ArrayList<>();

    // Mandatory Parallel String Arrays as required by rubric instructions
    private String[] sentMessagesArray = new String[0];
    private String[] disregardedMessagesArray = new String[0];
    private String[] storedMessagesArray = new String[0];
    private String[] messageHashArray = new String[0];
    private String[] messageIdArray = new String[0];

    /**
     * Adds an active object record and keeps parallel arrays updated.
     */
    public void addMessage(Message msg) {
        allMessages.add(msg);
        synchronizeParallelArrays();
    }

    /**
     * Loops through the list to build up updated clean data states for parallel arrays.
     */
    public void synchronizeParallelArrays() {
        ArrayList<String> sentList = new ArrayList<>();
        ArrayList<String> disregardedList = new ArrayList<>();
        ArrayList<String> storedList = new ArrayList<>();
        ArrayList<String> hashList = new ArrayList<>();
        ArrayList<String> idList = new ArrayList<>();

        for (Message m : allMessages) {
            hashList.add(m.getMessageHash());
            idList.add(m.getMessageId());
            
            if ("Sent".equalsIgnoreCase(m.getStatusFlag())) {
                sentList.add(m.getMessageText());
            } else if ("Disregard".equalsIgnoreCase(m.getStatusFlag())) {
                disregardedList.add(m.getMessageText());
            } else if ("Stored".equalsIgnoreCase(m.getStatusFlag())) {
                storedList.add(m.getMessageText());
            }
        }

        sentMessagesArray = sentList.toArray(new String[0]);
        disregardedMessagesArray = disregardedList.toArray(new String[0]);
        storedMessagesArray = storedList.toArray(new String[0]);
        messageHashArray = hashList.toArray(new String[0]);
        messageIdArray = idList.toArray(new String[0]);
    }

    /**
     * Prints recipients for all messages explicitly set to 'Stored'.
     */
    public void displayStoredSendersAndRecipients() {
        System.out.println("\n--- Stored Message Recipients ---");
        boolean matchesFound = false;
        for (Message m : allMessages) {
            if ("Stored".equalsIgnoreCase(m.getStatusFlag())) {
                System.out.println("Recipient Phone Number: " + m.getRecipient());
                matchesFound = true;
            }
        }
        if (!matchesFound) {
            System.out.println("No explicitly stored messages found in memory.");
        }
    }

    /**
     * Scans items to find the text payload with the longest character count.
     */
    public String getLongestStoredMessage() {
        String longestText = "";
        for (Message m : allMessages) {
            if ("Stored".equalsIgnoreCase(m.getStatusFlag())) {
                if (m.getMessageText().length() > longestText.length()) {
                    longestText = m.getMessageText();
                }
            }
        }
        return longestText.isEmpty() ? "No stored messages available." : longestText;
    }

    /**
     * Locates a message using its unique 10-digit ID.
     */
    public String searchByMessageId(String targetId) {
        for (Message m : allMessages) {
            if (m.getMessageId().equals(targetId)) {
                return "Found! \nRecipient: " + m.getRecipient() + "\nMessage Content: " + m.getMessageText();
            }
        }
        return "Message ID not found.";
    }

    /**
     * Collects all message text bodies sent to a target recipient number.
     */
    public ArrayList<String> searchAllMessagesForRecipient(String recipientNumber) {
        ArrayList<String> results = new ArrayList<>();
        for (Message m : allMessages) {
            if (m.getRecipient().equals(recipientNumber)) {
                results.add(m.getMessageText());
            }
        }
        return results;
    }

    /**
     * Removes an individual message from storage using its unique hash code.
     * Prevents ConcurrentModificationExceptions safely.
     */
    public boolean deleteMessageByHash(String targetHash) {
        for (int i = 0; i < allMessages.size(); i++) {
            Message m = allMessages.get(i);
            if (m.getMessageHash().equalsIgnoreCase(targetHash)) {
                String bodySnapshot = m.getMessageText();
                allMessages.remove(i);
                synchronizeParallelArrays(); // Keep arrays clean
                System.out.println("Success: Message \"" + bodySnapshot + "\" has been deleted.");
                return true;
            }
        }
        return false;
    }

    /**
     * Outputs a complete tracking diagnostics file report.
     */
    public void printFullMessageReport() {
        System.out.println("\n=== TOTAL MESSAGE REPORT ===");
        if (allMessages.isEmpty()) {
            System.out.println("No messages have been created yet.");
            return;
        }
        for (Message m : allMessages) {
            System.out.println("ID: " + m.getMessageId() + 
                               " | Hash: " + m.getMessageHash() + 
                               " | Recipient: " + m.getRecipient() + 
                               " | Status: " + m.getStatusFlag() + 
                               " | Text: " + m.getMessageText());
        }
    }

    public int returnTotalMessagesCount() {
        return allMessages.size();
    }

    // Getters for Parallel Arrays
    public String[] getSentMessagesArray() { return sentMessagesArray; }
    public String[] getDisregardedMessagesArray() { return disregardedMessagesArray; }
    public String[] getStoredMessagesArray() { return storedMessagesArray; }
    public String[] getMessageHashArray() { return messageHashArray; }
    public String[] getMessageIdArray() { return messageIdArray; }
}