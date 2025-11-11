/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.managemessage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_Lab
 */
public class ManageMessageIT {
    
    public ManageMessageIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() throws Exception {
    }
    
    @AfterEach
    public void tea    /**
     * Test of main method, of class ManageMessage.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        ManageMessage.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fillArrays method, of class ManageMessage.
     */
    @Test
    public void testFillArrays() {
        System.out.println(" We are leaving within the next hour!");
        ManageMessage.fillArrays();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showmessagesSent method, of class ManageMessage.
     */
    @Test
    public void testShowmessagesSent() {
        System.out.println("Are your bags packed? ");
        ManageMessage.showmessagesSent();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showLongestMessages method, of class ManageMessage.
     */
    @Test
    public void testShowLongestMessages() {
        System.out.println("You will be left behind if you are not serious. ");
        ManageMessage.showLongestMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchMessageByID method, of class ManageMessage.
     */
    @Test
    public void testSearchMessageByID() {
        System.out.println("It is dinner time!");
        String id = "0838884567";
        ManageMessage.searchMessageByID(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayReport method, of class ManageMessage.
     */
    @Test
    public void testShowReport() {
        System.out.println("showReport");
        ManageMessage.showReport();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }


    }
    

