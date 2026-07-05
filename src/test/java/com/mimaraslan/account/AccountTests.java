package com.mimaraslan.account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Account Entity Tests")
class AccountTests {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account("test@example.com", "password123", "testuser", "John", "Doe", "1234567890");
    }

    // Constructor Tests
    @Test
    @DisplayName("Should create account with no-arg constructor")
    void testNoArgConstructor() {
        Account emptyAccount = new Account();
        assertNull(emptyAccount.getId());
        assertNull(emptyAccount.getEmail());
        assertNull(emptyAccount.getPassword());
        assertNull(emptyAccount.getUsername());
        assertNull(emptyAccount.getFirstName());
        assertNull(emptyAccount.getLastName());
        assertNull(emptyAccount.getPhoneNumber());
    }

    @Test
    @DisplayName("Should create account with full-arg constructor")
    void testFullArgConstructor() {
        assertEquals("test@example.com", account.getEmail());
        assertEquals("password123", account.getPassword());
        assertEquals("testuser", account.getUsername());
        assertEquals("John", account.getFirstName());
        assertEquals("Doe", account.getLastName());
        assertEquals("1234567890", account.getPhoneNumber());
        assertNull(account.getId());
    }

    // Getter/Setter Tests
    @Test
    @DisplayName("Should set and get id")
    void testIdGetterSetter() {
        account.setId(1L);
        assertEquals(1L, account.getId());
    }

    @Test
    @DisplayName("Should set and get email")
    void testEmailGetterSetter() {
        account.setEmail("newemail@example.com");
        assertEquals("newemail@example.com", account.getEmail());
    }

    @Test
    @DisplayName("Should set and get password")
    void testPasswordGetterSetter() {
        account.setPassword("newpassword456");
        assertEquals("newpassword456", account.getPassword());
    }

    @Test
    @DisplayName("Should set and get username")
    void testUsernameGetterSetter() {
        account.setUsername("newusername");
        assertEquals("newusername", account.getUsername());
    }

    @Test
    @DisplayName("Should set and get firstName")
    void testFirstNameGetterSetter() {
        account.setFirstName("Jane");
        assertEquals("Jane", account.getFirstName());
    }

    @Test
    @DisplayName("Should set and get lastName")
    void testLastNameGetterSetter() {
        account.setLastName("Smith");
        assertEquals("Smith", account.getLastName());
    }

    @Test
    @DisplayName("Should set and get phoneNumber")
    void testPhoneNumberGetterSetter() {
        account.setPhoneNumber("9876543210");
        assertEquals("9876543210", account.getPhoneNumber());
    }

    // Equals Tests
    @Test
    @DisplayName("Should be equal when comparing same account instance")
    void testEqualsSameInstance() {
        assertEquals(account, account);
    }

    @Test
    @DisplayName("Should be equal when both accounts have same id")
    void testEqualsWithSameId() {
        account.setId(1L);
        Account account2 = new Account("different@example.com", "different", "different", "Jane", "Smith", "9999999999");
        account2.setId(1L);
        assertEquals(account, account2);
    }

    @Test
    @DisplayName("Should not be equal when accounts have different id")
    void testNotEqualsWithDifferentId() {
        account.setId(1L);
        Account account2 = new Account("test@example.com", "password123", "testuser", "John", "Doe", "1234567890");
        account2.setId(2L);
        assertNotEquals(account, account2);
    }

    @Test
    @DisplayName("Should not be equal when comparing with null")
    void testNotEqualsWithNull() {
        assertNotEquals(account, null);
    }

    @Test
    @DisplayName("Should not be equal when comparing with different type")
    void testNotEqualsWithDifferentType() {
        assertNotEquals(account, "not an account");
    }

    @Test
    @DisplayName("Should be equal when both have null id")
    void testEqualsBothNullId() {
        Account account1 = new Account("email1@example.com", "pass1", "user1", "John", "Doe", "1111111111");
        Account account2 = new Account("email2@example.com", "pass2", "user2", "Jane", "Smith", "2222222222");
        assertEquals(account1, account2);
    }

    // HashCode Tests
    @Test
    @DisplayName("Should have consistent hashCode for same id")
    void testHashCodeConsistency() {
        account.setId(1L);
        int hashCode1 = account.hashCode();
        int hashCode2 = account.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    @DisplayName("Should have same hashCode for accounts with same id")
    void testHashCodeEqualForSameId() {
        account.setId(1L);
        Account account2 = new Account("different@example.com", "different", "different", "Jane", "Smith", "9999999999");
        account2.setId(1L);
        assertEquals(account.hashCode(), account2.hashCode());
    }

    @Test
    @DisplayName("Should have different hashCode for accounts with different id")
    void testHashCodeDifferentForDifferentId() {
        account.setId(1L);
        Account account2 = new Account("test@example.com", "password123", "testuser", "John", "Doe", "1234567890");
        account2.setId(2L);
        assertNotEquals(account.hashCode(), account2.hashCode());
    }

    // ToString Tests
    @Test
    @DisplayName("Should return string representation with id and email")
    void testToStringContainsIdAndEmail() {
        account.setId(1L);
        String str = account.toString();
        assertTrue(str.contains("Account"));
        assertTrue(str.contains("id=1"));
        assertTrue(str.contains("test@example.com"));
    }

    @Test
    @DisplayName("Should return string representation with username")
    void testToStringContainsUsername() {
        String str = account.toString();
        assertTrue(str.contains("testuser"));
    }

    @Test
    @DisplayName("Should not be null")
    void testToStringNotNull() {
        assertNotNull(account.toString());
    }
}

