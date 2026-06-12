package com.mycompany.part3;

import java.util.Scanner;
import java.util.ArrayList;

/**
 * Main class that runs the QuickChat application menu and user workflow.
 * Provides easy-to-read console directions.
 */
public class Part3 {
    
    public static void main(String[] args) {
        Scanner scannerInput = new Scanner(System.in);
        Login securitySystem = new Login();
        Manager coreManager = new Manager();

        System.out.println("=== Welcome to QuickChat ===");
        System.out.println("Please register your account first:");
        
        System.out.print("Enter Username: ");
        String usernameInput = scannerInput.nextLine();
        
        System.out.print("Enter Password: ");
        String passwordInput = scannerInput.nextLine();
        
        System.out.print("Enter Cell Phone Number: ");
        String cellInput = scannerInput.nextLine();

        // Perform user registration check
        String registrationOutcome = securitySystem.registerUser(usernameInput, passwordInput, cellInput);
        System.out.println("\n" + registrationOutcome);

        // Safely close application if the registration did not succeed
        if (!registrationOutcome.contains("successful")) {
            System.out.println("Closing application due to registration failure.");
            scannerInput.close();
            return;
        }

        // Verification and Login Loop
        boolean authenticated = false;
        while (!authenticated) {
            System.out.println("\n--- Login Verification ---");
            System.out.print("Enter Username: ");
            String loginUser = scannerInput.nextLine();
            
            System.out.print("Enter Password: ");
            String loginPass = scannerInput.nextLine();

            boolean validationStatusCheck = securitySystem.loginUser(loginUser, loginPass);
            System.out.println(securitySystem.returnLoginStatus(validationStatusCheck));
            
            if (validationStatusCheck) {
                authenticated = true;
            }
        }

        // Post-Authentication Application Menu Loop
        boolean processMenuLoopFlag = true;
        while (processMenuLoopFlag) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Stored Messages Menu (Reports & Search)");
            System.out.println("4) Quit");
            System.out.print("Select an option (1-4): ");
            
            int menuChoice = -1;
            if (scannerInput.hasNextInt()) {
                menuChoice = scannerInput.nextInt();
                scannerInput.nextLine(); // Clear scanner buffer residue
            } else {
                scannerInput.nextLine(); // Clear invalid input
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                continue;
            }

            switch (menuChoice) {
                case 1:
                    int messageBatchLimit = 0;
                    while (true) {
                        System.out.print("\nHow many messages would you like to enter? ");
                        if (scannerInput.hasNextInt()) {
                            messageBatchLimit = scannerInput.nextInt();
                            scannerInput.nextLine();
                            if (messageBatchLimit > 0) {
                                break;
                            }
                            System.out.println("Please enter a number greater than 0.");
                        } else {
                            scannerInput.nextLine();
                            System.out.println("Please enter a valid whole number.");
                        }
                    }

                    for (int i = 0; i < messageBatchLimit; i++) {
                        System.out.println("\n--- Entering Message " + (i + 1) + " of " + messageBatchLimit + " ---");
                        System.out.print("Enter recipient cell phone number: ");
                        String cellTarget = scannerInput.nextLine();
                        
                        String messageContent = "";
                        while (true) {
                            System.out.print("Enter message text (maximum 250 characters): ");
                            messageContent = scannerInput.nextLine();
                            if (messageContent.length() <= 250) {
                                break;
                            }
                            System.out.println("Your message is too long! It must be 250 characters or less.");
                        }

                        // Create a new Message instance
                        Message processingMsgObject = new Message(i, cellTarget, messageContent);
                        System.out.println("Status: " + processingMsgObject.checkRecipientCell());
                        
                        int deliveryInstructionChoice = -1;
                        while (true) {
                            System.out.println("Choose routing action: 1 = Send, 2 = Disregard, 3 = Store");
                            System.out.print("Enter choice (1, 2, or 3): ");
                            if (scannerInput.hasNextInt()) {
                                deliveryInstructionChoice = scannerInput.nextInt();
                                scannerInput.nextLine();
                                if (deliveryInstructionChoice >= 1 && deliveryInstructionChoice <= 3) {
                                    break;
                                }
                            } else {
                                scannerInput.nextLine();
                            }
                            System.out.println("Invalid choice. Please pick 1, 2, or 3.");
                        }

                        System.out.println(processingMsgObject.sentMessage(deliveryInstructionChoice));
                        coreManager.addMessage(processingMsgObject);

                        // Display confirmation summary receipt
                        System.out.println("\n--- Message Summary Receipt ---");
                        System.out.println("Message ID: " + processingMsgObject.getMessageId());
                        System.out.println("Message Hash: " + processingMsgObject.getMessageHash());
                        System.out.println("Recipient: " + processingMsgObject.getRecipient());
                        System.out.println("Content: " + processingMsgObject.getMessageText());
                    }
                    break;

                case 2:
                    System.out.println("\n--- Recently Sent Messages ---");
                    String[] sentArray = coreManager.getSentMessagesArray();
                    if (sentArray.length == 0) {
                        System.out.println("No messages have been sent during this session.");
                    } else {
                        for (String text : sentArray) {
                            System.out.println("- " + text);
                        }
                    }
                    break;

                case 3:
                    // Reporting and database management sub-menu
                    System.out.println("\n--- Stored Messages Data Menu ---");
                    System.out.println("a) Display all stored recipients");
                    System.out.println("b) View the longest stored message");
                    System.out.println("c) Search for a message using its 10-digit ID");
                    System.out.println("d) Search for all messages sent to a specific recipient");
                    System.out.println("e) Delete a message using its unique hash code");
                    System.out.println("f) View the full message report");
                    System.out.print("Please select an option (a-f): ");
                    String subMenuChoice = scannerInput.nextLine().toLowerCase().trim();

                    switch (subMenuChoice) {
                        case "a":
                            coreManager.displayStoredSendersAndRecipients();
                            break;
                        case "b":
                            System.out.println("Longest stored message content: " + coreManager.getLongestStoredMessage());
                            break;
                        case "c":
                            System.out.print("Enter the 10-digit message ID to search for: ");
                            String idQuery = scannerInput.nextLine();
                            System.out.println(coreManager.searchByMessageId(idQuery));
                            break;
                        case "d":
                            System.out.print("Enter the recipient cell phone number to search for: ");
                            String recipientQuery = scannerInput.nextLine();
                            ArrayList<String> matchingResultBodies = coreManager.searchAllMessagesForRecipient(recipientQuery);
                            System.out.println("Messages found for this recipient: " + matchingResultBodies);
                            break;
                        case "e":
                            System.out.print("Enter the unique message hash code to delete: ");
                            String hashQuery = scannerInput.nextLine();
                            boolean trackingDeletionStatusFlag = coreManager.deleteMessageByHash(hashQuery);
                            if (!trackingDeletionStatusFlag) {
                                System.out.println("Error: No message was found matching that hash code.");
                            }
                            break;
                        case "f":
                            coreManager.printFullMessageReport();
                            break;
                        default:
                            System.out.println("Invalid choice. Please enter a letter from a to f.");
                    }
                    break;

                case 4:
                    processMenuLoopFlag = false;
                    System.out.println("\nShutting down the system. Goodbye!");
                    System.out.println("Total messages processed during this session: " + coreManager.returnTotalMessagesCount());
                    break;

                default:
                    System.out.println("Invalid choice. Please select a valid number from the menu options.");
            }
        }
        scannerInput.close();
    }
}