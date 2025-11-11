/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



package com.mycompany.managemessage;



/**
 *
 * @author RC_Student_Lab
 */
public class ManageMessage {

    //Declaration of arrays 
    
    static String[] messagesSent = new String[5];
    static String[] messagesDisregarded =  new String[5];
    static String[] messagesStored = new String[5];   
    static String[] messagesID = new String [5];
   
    
    public static void main(String[] args) {
        fillArrays();
        showmessagesSent();
        showLongestMessages();
        searchMessageByID("0838884567");
        
        
    }
    
    //Arrays
    public static void fillArrays(){
        messagesSent[0] = "Did you get the cake?";
        messagesSent[1] = "It is dinner time!";
        messagesDisregarded[0] = "Yohoooo, I am at your gate.";
        messagesStored[0] = "Where are you? You are late! I have asked you to be on time.";
        messagesStored[1]= "Ok, I am leaving without you.";
    }
     
    //Sent Messages    
    public static void showmessagesSent(){
        System.out.println("MessagesSent: ");
        for (String msg : messagesSent){
            if (msg != null)
                System.out.println(msg);
           
        }
        
    }
    //Longest sent Message
    public static void showLongestMessages(){
        String longest = "";
        for(String msg : messagesSent){
            if (msg != null && msg.length()> longest.length())
                longest = msg;
        }
        
        for (String msg : messagesStored){
            if (msg != null && msg.length() > longest.length())
                longest = msg;
        }
        System.out.println("LongestMessage: " + longest);
    }
        
    // ID Search
    public static void searchMessageByID(String id) {
    for (int i = 0; i < messageIDs.length; i++) {
        if (messagesID[i] != null && messagesID[i].equals(id)) {
            System.out.println("Message found: " + messagesSent[i]);
            return;
        }
    }
    System.out.println("Message ID not found.");
}
    
    
    }









