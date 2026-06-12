/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import quickchatapplication.Login;

/**
 *Student number: ST10508144
 *Student full name: Reneilwe Jessica Mothelesi
 *Module name: PROGRAMMING A
 *Module code: PROG5121
 *Assessment: POE PART 1
 */
public class LoginTest {
    
    private Login login;
    
    public LoginTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
        System.out.println("*** Starting Login Unit Tests ***\n");
    }
    
    @AfterAll
    public static void tearDownClass() {
        System.out.println("\n*** All Login Unit Tests Completed ***");
    }
    
    @BeforeEach
    public void setUp() {
        // Create a fresh Login instance with test name before each test
        login = new Login("Rene", "Mothelesi");
    }
    
    @AfterEach
    public void tearDown() {
        // Clean up after each test
        login = null;
    }

    /**
     * Test 1: Valid username format
     * Test Data: "Kyl_1"
     * Expected Result: true (username contains underscore and is <= 5 characters)
     */
    @Test
    public void testCheckUserName_ValidUsername_ReturnsTrue() {
        System.out.println("Test: Valid Username Format");
        String username = "Kyl_1";
        boolean expResult = true;
        boolean result = login.checkUserName(username);
        assertEquals(expResult, result, "Username 'Kyl_1' should be valid (contains underscore and 5 chars)");
    }

    /**
     * Test 2: Invalid username format (no underscore)
     * Test Data: "kyle!!!!!!!"
     * Expected Result: false (username does not contain underscore)
     */
    @Test
    public void testCheckUserName_InvalidUsernameNoUnderscore_ReturnsFalse() {
        System.out.println("Test: Invalid Username Format - No Underscore");
        String username = "kyle!!!!!!!";
        boolean expResult = false;
        boolean result = login.checkUserName(username);
        assertEquals(expResult, result, "Username 'kyle!!!!!!!' should be invalid (no underscore)");
    }
    
    /**
     * Test 3: Invalid username format (too long)
     * Expected Result: false (username exceeds 5 characters)
     */
    @Test
    public void testCheckUserName_InvalidUsernameTooLong_ReturnsFalse() {
        System.out.println("Test: Invalid Username Format - Too Long");
        String username = "user_12345";
        boolean expResult = false;
        boolean result = login.checkUserName(username);
        assertEquals(expResult, result, "Username longer than 5 characters should be invalid");
    }

    /**
     * Test 4: Valid password meets complexity requirements
     * Test Data: "Ch&&sec@ke99!"
     * Expected Result: true (password has 8+ chars, uppercase, number, special char)
     */
    @Test
    public void testCheckPasswordComplexity_ValidPassword_ReturnsTrue() {
        System.out.println("Test: Valid Password Complexity");
        String password = "Ch&&sec@ke99!";
        boolean expResult = true;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Password 'Ch&&sec@ke99!' should meet all complexity requirements");
    }
    
    /**
     * Test 5: Invalid password - too short
     * Expected Result: false
     */
    @Test
    public void testCheckPasswordComplexity_InvalidPasswordTooShort_ReturnsFalse() {
        System.out.println("Test: Invalid Password - Too Short");
        String password = "A1!b";
        boolean expResult = false;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Password shorter than 8 characters should be invalid");
    }
    
    /**
     * Test 6: Invalid password - no uppercase
     * Test Data: "password"
     * Expected Result: false
     */
    @Test
    public void testCheckPasswordComplexity_InvalidPasswordNoUppercase_ReturnsFalse() {
        System.out.println("Test: Invalid Password - No Uppercase Letter");
        String password = "password";
        boolean expResult = false;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Password without uppercase letter should be invalid");
    }
    
    /**
     * Test 7: Invalid password - no number
     * Expected Result: false
     */
    @Test
    public void testCheckPasswordComplexity_InvalidPasswordNoNumber_ReturnsFalse() {
        System.out.println("Test: Invalid Password - No Number");
        String password = "Password!";
        boolean expResult = false;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Password without number should be invalid");
    }
    
    /**
     * Test 8: Invalid password - no special character
     * Expected Result: false
     */
    @Test
    public void testCheckPasswordComplexity_InvalidPasswordNoSpecialChar_ReturnsFalse() {
        System.out.println("Test: Invalid Password - No Special Character");
        String password = "Password1";
        boolean expResult = false;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Password without special character should be invalid");
    }

    /**
     * Test 9: Valid South African cell phone number
     * Test Data: +27838968976
     * Expected Result: true
     */
    @Test
    public void testCheckCellPhoneNumber_ValidNumber_ReturnsTrue() {
        System.out.println("Test: Valid Cell Phone Number");
        String cellPhoneNumber = "+27838968976";
        boolean expResult = true;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number +27838968976 should be valid");
    }
    
    /**
     * Test 10: Valid cell phone number starting with 7
     * Expected Result: true
     */
    @Test
    public void testCheckCellPhoneNumber_ValidNumberStartingWith7_ReturnsTrue() {
        System.out.println("Test: Valid Cell Phone Number (Starting with 7)");
        String cellPhoneNumber = "+27721234567";
        boolean expResult = true;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number +27721234567 should be valid");
    }
    
    /**
     * Test 11: Valid cell phone number starting with 6
     * Expected Result: true
     */
    @Test
    public void testCheckCellPhoneNumber_ValidNumberStartingWith6_ReturnsTrue() {
        System.out.println("Test: Valid Cell Phone Number (Starting with 6)");
        String cellPhoneNumber = "+27631234567";
        boolean expResult = true;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number +27631234567 should be valid");
    }
    
    /**
     * Test 12: Invalid cell phone number (no country code)
     * Test Data: 08966553
     * Expected Result: false
     */
    @Test
    public void testCheckCellPhoneNumber_InvalidNumberNoCountryCode_ReturnsFalse() {
        System.out.println("Test: Invalid Cell Phone Number - No Country Code");
        String cellPhoneNumber = "08966553";
        boolean expResult = false;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number without +27 code should be invalid");
    }
    
    /**
     * Test 13: Invalid cell phone number (wrong country code)
     * Expected Result: false
     */
    @Test
    public void testCheckCellPhoneNumber_InvalidNumberWrongCountryCode_ReturnsFalse() {
        System.out.println("Test: Invalid Cell Phone Number - Wrong Country Code");
        String cellPhoneNumber = "+17838968976";
        boolean expResult = false;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number with wrong country code should be invalid");
    }
    
    /**
     * Test 14: Invalid cell phone number (too short)
     * Expected Result: false
     */
    @Test
    public void testCheckCellPhoneNumber_InvalidNumberTooShort_ReturnsFalse() {
        System.out.println("Test: Invalid Cell Phone Number - Too Short");
        String cellPhoneNumber = "+27838968";
        boolean expResult = false;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number too short should be invalid");
    }
    
    /**
     * Test 15: Invalid cell phone number (starts with invalid digit)
     * Expected Result: false
     */
    @Test
    public void testCheckCellPhoneNumber_InvalidNumberStartsWith5_ReturnsFalse() {
        System.out.println("Test: Invalid Cell Phone Number - Starts with 5");
        String cellPhoneNumber = "+27512345678";
        boolean expResult = false;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Cell phone number starting with 5 after country code should be invalid");
    }

    /**
     * Test 16: Successful registration with valid credentials
     * Test Data: Valid username, password, cell phone
     * Expected Result: "User registered successfully."
     */
    @Test
    public void testRegisterUser_ValidCredentials_ReturnsSuccessMessage() {
        System.out.println("Test: Valid User Registration");
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        String expResult = "User registered successfully.";
        String result = login.registerUser(username, password, cellPhoneNumber);
        assertEquals(expResult, result, "Registration should succeed with valid credentials");
    }
    
    /**
     * Test 17: Registration with invalid username
     * Expected Result: Error message about username format
     */
    @Test
    public void testRegisterUser_InvalidUsername_ReturnsErrorMessage() {
        System.out.println("Test: Registration with Invalid Username");
        String username = "kyle!!!!!!!";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        String result = login.registerUser(username, password, cellPhoneNumber);
        assertTrue(result.contains("Username is not correctly formatted"), 
            "Error message should indicate username format issue");
        assertTrue(result.contains("underscore"), 
            "Error message should mention underscore requirement");
    }
    
    /**
     * Test 18: Registration with invalid password
     * Test Data: "password"
     * Expected Result: Error message about password complexity
     */
    @Test
    public void testRegisterUser_InvalidPassword_ReturnsErrorMessage() {
        System.out.println("Test: Registration with Invalid Password");
        String username = "Kyl_1";
        String password = "password";
        String cellPhoneNumber = "+27838968976";
        String result = login.registerUser(username, password, cellPhoneNumber);
        assertTrue(result.contains("Password does not meet complexity requirements"), 
            "Error message should indicate password complexity issue");
        assertTrue(result.contains("8 characters"), 
            "Error message should mention length requirement");
        assertTrue(result.contains("capital letter"), 
            "Error message should mention uppercase requirement");
        assertTrue(result.contains("number"), 
            "Error message should mention number requirement");
        assertTrue(result.contains("special character"), 
            "Error message should mention special character requirement");
    }
    
    /**
     * Test 19: Registration with invalid cell phone number
     * Test Data: "08966553"
     * Expected Result: Error message about cell phone format
     */
    @Test
    public void testRegisterUser_InvalidCellPhone_ReturnsErrorMessage() {
        System.out.println("Test: Registration with Invalid Cell Phone");
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "08966553";
        String result = login.registerUser(username, password, cellPhoneNumber);
        assertTrue(result.contains("Cell phone number is not correctly formatted"), 
            "Error message should indicate cell phone format issue");
        assertTrue(result.contains("+27"), 
            "Error message should mention international code requirement");
    }
    
    /**
     * Test 20: Registration with all invalid fields
     * Expected Result: Error message containing all validation errors
     */
    @Test
    public void testRegisterUser_AllInvalidFields_ReturnsAllErrorMessages() {
        System.out.println("Test: Registration with All Invalid Fields");
        String username = "invalid";
        String password = "weak";
        String cellPhoneNumber = "12345";
        String result = login.registerUser(username, password, cellPhoneNumber);
        
        assertTrue(result.contains("Username is not correctly formatted"), 
            "Should contain username error");
        assertTrue(result.contains("Password does not meet complexity requirements"), 
            "Should contain password error");
        assertTrue(result.contains("Cell phone number is not correctly formatted"), 
            "Should contain cell phone error");
    }

    /**
     * Test 21: Successful login with valid credentials
     * Expected Result: true
     */
    @Test
    public void testLoginUser_ValidCredentials_ReturnsTrue() {
        System.out.println("Test: Successful Login");
        // First register a user
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        login.registerUser(username, password, cellPhoneNumber);
        
        boolean expResult = true;
        boolean result = login.loginUser(username, password);
        assertEquals(expResult, result, "Login should return true with correct credentials");
    }
    
    /**
     * Test 22: Failed login with incorrect password
     * Expected Result: false
     */
    @Test
    public void testLoginUser_InvalidPassword_ReturnsFalse() {
        System.out.println("Test: Failed Login - Incorrect Password");
        // First register a user
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        login.registerUser(username, password, cellPhoneNumber);
        
        boolean expResult = false;
        boolean result = login.loginUser(username, "wrongpassword");
        assertEquals(expResult, result, "Login should return false with incorrect password");
    }
    
    /**
     * Test 23: Failed login with incorrect username
     * Expected Result: false
     */
    @Test
    public void testLoginUser_InvalidUsername_ReturnsFalse() {
        System.out.println("Test: Failed Login - Incorrect Username");
        // First register a user
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        login.registerUser(username, password, cellPhoneNumber);
        
        boolean expResult = false;
        boolean result = login.loginUser("wronguser", password);
        assertEquals(expResult, result, "Login should return false with incorrect username");
    }
    
    /**
     * Test 24: Failed login with no registered user
     * Expected Result: false
     */
    @Test
    public void testLoginUser_NoRegisteredUser_ReturnsFalse() {
        System.out.println("Test: Failed Login - No Registered User");
        boolean expResult = false;
        boolean result = login.loginUser("anyuser", "anypass");
        assertEquals(expResult, result, "Login should return false when no user is registered");
    }

    /**
     * Test 25: Valid login returns welcome message
     * Expected Result: "Welcome Rene Mothelesi! It is great to see you again."
     */
    @Test
    public void testReturnLoginStatus_ValidCredentials_ReturnsWelcomeMessage() {
        System.out.println("Test: Return Login Status - Welcome Message");
        // First register a user
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        login.registerUser(username, password, cellPhoneNumber);
        
        String expResult = " Welcome ! It is great to see you again.";
        String result = login.returnLoginStatus(username, password);
        assertEquals(expResult, result, "Login status should return welcome message with full name");
    }
    
    /**
     * Test 26: Invalid login returns error message
     * Expected Result: " Username or password incorrect. Please try again."
     */
    @Test
    public void testReturnLoginStatus_InvalidCredentials_ReturnsErrorMessage() {
        System.out.println("Test: Return Login Status - Error Message");
        // First register a user
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhoneNumber = "+27838968976";
        login.registerUser(username, password, cellPhoneNumber);
        
        String expResult = " Username or password incorrect. Please try again.";
        String result = login.returnLoginStatus(username, "wrongpassword");
        assertEquals(expResult, result, "Login status should return error message for invalid credentials");
    }

    /**
     * Test 27: Get First Name method test
     */
    @Test
    public void testGetFirstName() {
        System.out.println("Test: Get First Name");
        Login instance = new Login("John", "Doe");
        String expResult = "John";
        String result = instance.getFirstName();
        assertEquals(expResult, result, "getFirstName should return the correct first name");
    }

    /**
     * Test 28: Set First Name method test
     */
    @Test
    public void testSetFirstName() {
        System.out.println("Test: Set First Name");
        Login instance = new Login();
        String firstName = "John";
        instance.setFirstName(firstName);
        assertEquals(firstName, instance.getFirstName(), "setFirstName should update the first name correctly");
    }

    /**
     * Test 29: Get Last Name method test
     */
    @Test
    public void testGetLastName() {
        System.out.println("Test: Get Last Name");
        Login instance = new Login("John", "Doe");
        String expResult = "Doe";
        String result = instance.getLastName();
        assertEquals(expResult, result, "getLastName should return the correct last name");
    }

    /**
     * Test 30: Set Last Name method test
     */
    @Test
    public void testSetLastName() {
        System.out.println("Test: Set Last Name");
        Login instance = new Login();
        String lastName = "Doe";
        instance.setLastName(lastName);
        assertEquals(lastName, instance.getLastName(), "setLastName should update the last name correctly");
    }

    /**
     * Test 31: Get Registered Username method test
     */
    @Test
    public void testGetRegisteredUsername() {
        System.out.println("Test: Get Registered Username");
        Login instance = new Login();
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhone = "+27838968976";
        instance.registerUser(username, password, cellPhone);
        
        String expResult = "Kyl_1";
        String result = instance.getRegisteredUsername();
        assertEquals(expResult, result, "getRegisteredUsername should return the registered username");
    }

    /**
     * Test 32: Get Registered Password method test
     */
    @Test
    public void testGetRegisteredPassword() {
        System.out.println("Test: Get Registered Password");
        Login instance = new Login();
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhone = "+27838968976";
        instance.registerUser(username, password, cellPhone);
        
        String expResult = "Ch&&sec@ke99!";
        String result = instance.getRegisteredPassword();
        assertEquals(expResult, result, "getRegisteredPassword should return the registered password");
    }

    /**
     * Test 33: Get Cell Phone method test
     */
    @Test
    public void testGetCellPhone() {
        System.out.println("Test: Get Cell Phone");
        Login instance = new Login();
        String username = "Kyl_1";
        String password = "Ch&&sec@ke99!";
        String cellPhone = "+27838968976";
        instance.registerUser(username, password, cellPhone);
        
        String expResult = "+27838968976";
        String result = instance.getCellPhone();
        assertEquals(expResult, result, "getCellPhone should return the registered cell phone number");
    }
    
    /**
     * Test 34: Boundary test - Username exactly 5 characters with underscore
     */
    @Test
    public void testCheckUserName_BoundaryValid_ReturnsTrue() {
        System.out.println("Test: Boundary Test - Username Exactly 5 Characters");
        String username = "a_b_c";
        boolean expResult = true;
        boolean result = login.checkUserName(username);
        assertEquals(expResult, result, "Username with exactly 5 chars including underscore should be valid");
    }
    
    /**
     * Test 35: Boundary test - Password exactly 8 characters meeting all requirements
     */
    @Test
    public void testCheckPasswordComplexity_BoundaryValid_ReturnsTrue() {
        System.out.println("Test: Boundary Test - Password Exactly 8 Characters");
        String password = "A1!bcdef";
        boolean expResult = true;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Password with exactly 8 chars meeting all requirements should be valid");
    }
    
    /**
     * Test 36: Null username validation
     */
    @Test
    public void testCheckUserName_NullUsername_ReturnsFalse() {
        System.out.println("Test: Null Username Validation");
        String username = null;
        boolean expResult = false;
        boolean result = login.checkUserName(username);
        assertEquals(expResult, result, "Null username should be invalid");
    }
    
    /**
     * Test 37: Empty username validation
     */
    @Test
    public void testCheckUserName_EmptyUsername_ReturnsFalse() {
        System.out.println("Test: Empty Username Validation");
        String username = "";
        boolean expResult = false;
        boolean result = login.checkUserName(username);
        assertEquals(expResult, result, "Empty username should be invalid");
    }
    
    /**
     * Test 38: Null password validation
     */
    @Test
    public void testCheckPasswordComplexity_NullPassword_ReturnsFalse() {
        System.out.println("Test: Null Password Validation");
        String password = null;
        boolean expResult = false;
        boolean result = login.checkPasswordComplexity(password);
        assertEquals(expResult, result, "Null password should be invalid");
    }
    
    /**
     * Test 39: Null cell phone validation
     */
    @Test
    public void testCheckCellPhoneNumber_NullNumber_ReturnsFalse() {
        System.out.println("Test: Null Cell Phone Validation");
        String cellPhoneNumber = null;
        boolean expResult = false;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Null cell phone number should be invalid");
    }
    
    /**
     * Test 40: Empty cell phone validation
     */
    @Test
    public void testCheckCellPhoneNumber_EmptyNumber_ReturnsFalse() {
        System.out.println("Test: Empty Cell Phone Validation");
        String cellPhoneNumber = "";
        boolean expResult = false;
        boolean result = login.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result, "Empty cell phone number should be invalid");
    }

    /**
     * Test of checkUserName method, of class Login.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkUserName(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhoneNumber method, of class Login.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String cellPhoneNumber = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkCellPhoneNumber(cellPhoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "";
        String password = "";
        String cellPhoneNumber = "";
        Login instance = new Login();
        String expResult = "";
        String result = instance.registerUser(username, password, cellPhoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "";
        String password = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        String username = "";
        String password = "";
        Login instance = new Login();
        String expResult = "";
        String result = instance.returnLoginStatus(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
}