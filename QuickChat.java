/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginuser;

/**
 *
 * @author Student
 */
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class QuickChat {
    
    // Arrays / Lists for messages stored
    static ArrayList<String> messageIDs = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> recipients = new ArrayList<>();
    static ArrayList<String> messages = new ArrayList<>();
    
    //Total messages sent
    static int totalMessagesSent =0;
    
    //=============== MESSAGE CLASS ===============
    static class Message {
        
        private final String messageID;
        private final int messageNumber;
        private final String recipient;
        private final String messageText;
        private final String messageHash;
        
        // Constructor
        public Message(int messageNumber , String recipient, String messageText) {
            this.messageNumber = messageNumber;
            this.recipient = recipient;
            this.messageText = messageText;
            this.messageID = generateMessageID();
            this.messageHash = createMessageHash();
        }
        // Gernerate a Random 10-digit Message ID
        private String generateMessageID() {
            Random random = new Random();
            
            long number = 1000000000L + 
                    (long)
        (random.nextDouble() * 8999999999L);
        
        return String.valueOf(number);
        }
        // Creates Message Hash
        private String createMessageHash() {
            String[] words = messageText.split(" ");
            
            String firstWord = words[0];
            String lastWord = words[words.length - 1];
            
            String hash = messageID.substring(0, 2)
                    + ":"
                    + 
                    messageNumber
                    + ":"
                    + firstWord
                    + lastWord;
            
            return hash.toUpperCase();
        }
        
        // Check Message ID Length
        public boolean checkMessageID() {
            return messageID.length() <= 10;
        }
        
        //Check Recipient Number
        public String checkRecipientCell() {
            if (recipient.startsWith("+") 
                    && recipient.length() <= 13) {
        return "Cell phone number successfully captured.";
        }
                        return "Cell phone is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
         
        // Check Message Length
        public String checkMessageLength() {
            if (messageText.length() <= 250) {
                return "Message ready to send.";
            }
            
            int exceeded = messageText.length() - 250;
            
            return "Message exceeds 250 characters by "
                    + exceeded + ", "
                    + "please reduce size.";
        }
        
        //Send , Store And Disregard
        public String sentMessage(int choice) {
            switch (choice) {
                case 1: totalMessagesSent++;
                
                
                    
                    // Store in arrays
                    
                    messageIDs.add(messageID);
                    messageHashes.add(messageHash);
                    recipients.add(recipient);
                    messages.add(messageText);
                    
                    return "Message successfully sent.";
                    
                case 2: return "Press 0 to delete the message.";
                
                case 3: storeMessageToJSON();
                    return "Message successfully stored.";
          
                default: return "Invalid option selected.";
            }
        }
        
        // Store in JSON File
        public void storeMessageToJSON() {
            
            try(FileWriter writer = new
                        FileWriter("storedMessages.json", true)) {
                       
                
                writer.write("{\n");
                
                writer.write("\"MessageID\":\"" + messageID + "\",\n");
                
                writer.write("\"MessageHash\":\"" + messageHash + "\",\n");
                
                writer.write("\"Recipient\":\"" + recipient + "\",\n");
                
                writer.write("\"Message\":\"" + messageText + "\",\n");
                
                writer.close();
                
            } catch (IOException e) {
                
                System.out.println("Error storing message.");        
            }
        }
        
        // Details for Print Details
        public void printMessage() {
            
            System.out.println("\n======== MESSAGE DETAILS ========");
            
            System.out.println("Message ID: " + messageID);
            System.out.println("Message Hash: " + messageHash);
            System.out.println("Recipient: " + recipient);
            System.out.println("Message: " + messageText);
            
            System.out.println("======================================");
        }
    }
    
    // ========== MAIN METHOD =========
    public static void main(String[] args) {
        
        try (Scanner input = new
Scanner(System.in)) {
        
        // Use your LoginUser class
        LoginUser app = new LoginUser();
        
        // ========= REGISTER =========
        
        System.out.println("==== USER REGISTRATION ====");
        
        System.out.println("Enter Username: ");
        String username = input.nextLine();
        
        System.out.print("Enter Password: ");
        
        String password = input.nextLine();
        
        System.out.print("Enter Phone Number (+27...): ");
        String phone = input.nextLine();
        
        String registerStatus = app.registerUser(username, password, phone);
        
        System.out.println(registerStatus);
        
        // ============= LOGIN ============
        
        System.out.println("\n===== LOGIN ======");
        
        System.out.print("Enter Username: ");
        
        String loginUser = input.nextLine();
        
        System.out.print("Enter Password: ");
        
        String loginPass = input.nextLine();
        
        // ACCESS AVAILABLE FOR QUICKCHAT ONLY IF LOGIN IS SUCCESSFUL
        
        if(app.loginUser(loginUser , loginPass)) {
            
            System.out.println("\nLogin successful!");
            System.out.println("Welcome to Quickchat.");
            
            // Ask number of messages
            System.out.print("\nHow many messages would you like to send? ");
            
            int numberofMessages = input.nextInt();
            input.nextLine();
            
            boolean running = true;
            
            while (running) {
                
                // MENU
                
                System.out.println("\n====== QUICKCHAT MENU =======");
                
                System.out.println("1.Send Messages");
                System.out.println("2.Display Recent Messages Sent");
                System.out.println("3 Quit");
                
                System.out.print("Choose option: ");
                
                int option = input.nextInt();
                input.nextLine();
                
                switch (option) {
                    
                    case 1:
                        
                        for (int i = 0; i < numberofMessages; i ++) {
                            
                            System.out.println(
                                    "\n------ Message "
                                    + (i + 1) + "------");
                            
                            System.out.print("Enter recipient number: ");
                            
                            String recipient = input.nextLine();
                            
                            System.out.print("Enter message: ");
                            
                            String text = input.nextLine();
                            
                            Message msg = new Message (i, 
                                                       recipient, 
                                                       text);
                            
                            // Validate recipient 
                            System.out.println( msg.checkRecipientCell());
                            
                            // Validate message length 
                            System.out.println(
                            msg.checkMessageLength());
                            
                            if (text.length() <= 250) {
                                
                                System.out.println("\nChoose option: ");
                                
                                System.out.println("1) Send Message");
                                
                                System.out.print("2) Disregard Message");
                                
                                System.out.println("3) Store Message");
                                
                                int sendChoice = 
                                        input.nextInt();
                                
                                        input.nextLine();
                                        
                                        String result =
                                                msg.sentMessage(sendChoice);
                                        
                                        System.out.println(result);
    // Details print if true
    if (sendChoice == 1) {
        
        msg.printMessage();
    
                            }
                        }
                }
                
        // Total sent 
        System.out.println("\nTotal messages sent: " + totalMessagesSent);
        
        break;
        
        //========== COMING SOON =========
        
        case 2:
        
        System.out.println("Coming soon.");
        
        break;
        
        //=========== QUIT ============
        
        case 3:
        
        running = false;
        
        System.out.println("Thank you for using QuickChat.");
        
        break;
        
        default:
        
        System.out.println("Invalid menu option.");
        
            }
        }
        
    } else {
    
        System.out.print("Login failed. Incorrect username or password.");
}
    input.close();
}
    }
}
        
        

        