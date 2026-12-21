/*
 * Author: Mark Andrew Brannan
 * Course: CS-320 Software Test Automation & QA
 * Assignment: Project One
 */
package Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        // Start each test with a fresh ContactService instance
        service = new ContactService();
    }

    @Test
    void testAddContactSuccessAndDuplicateId() {
        // Add a valid contact and verify it can be retrieved by ID
        Contact contact1 = new Contact("001", "Andrew", "Brannan", "4795551234", "123 Maple St");
        service.addContact(contact1);
        assertEquals(contact1, service.getContact("001"));

        // Reject duplicate contact IDs and null contact objects
        Contact duplicate = new Contact("001", "Mark", "Smith", "4795559999", "789 Pine Rd");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        // Add and then delete an existing contact
        Contact contact = new Contact("002", "Andrew", "Brannan", "4795551234", "123 Maple St");
        service.addContact(contact);
        service.deleteContact("002");
        assertNull(service.getContact("002"));

        // Reject deleting an already removed ID or a null ID
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("002"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    void testUpdateContactFields() {
        // Verify all updatable contact fields can be modified by ID
        Contact contact = new Contact("003", "Andrew", "Brannan", "4795551234", "123 Maple St");
        service.addContact(contact);

        service.updateFirstName("003", "Mark");
        service.updateLastName("003", "Jones");
        service.updatePhone("003", "4795550000");
        service.updateAddress("003", "999 Elm Ave");

        assertEquals("Mark", service.getContact("003").getFirstName());
        assertEquals("Jones", service.getContact("003").getLastName());
        assertEquals("4795550000", service.getContact("003").getPhone());
        assertEquals("999 Elm Ave", service.getContact("003").getAddress());
    }

    @Test
    void testUpdateNonExistentContactThrows() {
        // Reject updates targeting missing or null contact IDs
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("999", "Mark"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("999", "Jones"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("999", "4795550000"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("999", "999 Elm Ave"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(null, "Mark"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "Jones"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(null, "4795550000"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(null, "999 Elm Ave"));
    }

    @Test
    void testUpdateInvalidFieldValuesThrows() {
        // Reject null or out-of-bounds field updates on an existing contact
        Contact contact = new Contact("004", "Andrew", "Brannan", "4795551234", "123 Maple St");
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("004", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("004", "12345678901")); // 11 chars
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("004", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("004", "12345678901")); // 11 chars
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("004", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("004", "12345")); // wrong length
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("004", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("004", "1234567890123456789012345678901")); // 31 chars
    }
}
