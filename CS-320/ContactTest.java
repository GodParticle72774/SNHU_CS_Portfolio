/*
 * Author: Mark Andrew Brannan
 * Course: CS-320 Software Test Automation & QA
 * Assignment: Project One
 */
package Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testValidContactCreation() {
        // Verify valid contact creation including 10-char ID and 30-char address boundaries
        Contact contact = new Contact("1234567890", "Andrew", "Brannan", "4795551234", "123 Maple Street, Fayetteville");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Andrew", contact.getFirstName());
        assertEquals("Brannan", contact.getLastName());
        assertEquals("4795551234", contact.getPhone());
        assertEquals("123 Maple Street, Fayetteville", contact.getAddress());
    }

    @Test
    void testContactIdValidation() {
        // Reject null and over-length contact IDs
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact(null, "Andrew", "Brannan", "4795551234", "123 Maple St"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("12345678901", "Andrew", "Brannan", "4795551234", "123 Maple St")); // 11 chars
    }

    @Test
    void testFirstNameValidation() {
        // Reject null and over-length first names in the constructor
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("101", null, "Brannan", "4795551234", "123 Maple St"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("101", "Christopher", "Brannan", "4795551234", "123 Maple St")); // 11 chars

        // Verify valid setter update and reject null or over-length values
        Contact contact = new Contact("101", "Andrew", "Brannan", "4795551234", "123 Maple St");
        contact.setFirstName("Mark");
        assertEquals("Mark", contact.getFirstName());
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("12345678901")); // 11 chars
    }

    @Test
    void testLastNameValidation() {
        // Reject null and over-length last names in the constructor
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("102", "Andrew", null, "4795551234", "123 Maple St"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("102", "Andrew", "Brannan1234", "4795551234", "123 Maple St")); // 11 chars

        // Verify valid setter update and reject null or over-length values
        Contact contact = new Contact("102", "Andrew", "Brannan", "4795551234", "123 Maple St");
        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901")); // 11 chars
    }

    @Test
    void testPhoneValidation() {
        // Reject null, wrong-length, and non-digit phone numbers in the constructor
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("103", "Andrew", "Brannan", null, "123 Maple St"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("103", "Andrew", "Brannan", "479555123", "123 Maple St")); // 9 digits
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("103", "Andrew", "Brannan", "47955512345", "123 Maple St")); // 11 digits
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("103", "Andrew", "Brannan", "479555ABCD", "123 Maple St")); // non-digits

        // Verify valid setter update and reject null, wrong-length, and non-digit values
        Contact contact = new Contact("103", "Andrew", "Brannan", "4795551234", "123 Maple St");
        contact.setPhone("4795559876");
        assertEquals("4795559876", contact.getPhone());
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("479555123")); // 9 digits
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("47955512345")); // 11 digits
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("479555ABCD")); // non-digits
    }

    @Test
    void testAddressValidation() {
        // Reject null and over-length addresses in the constructor
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("104", "Andrew", "Brannan", "4795551234", null));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("104", "Andrew", "Brannan", "4795551234", "1234567890123456789012345678901")); // 31 chars

        // Verify valid setter update and reject null or over-length values
        Contact contact = new Contact("104", "Andrew", "Brannan", "4795551234", "123 Maple St");
        contact.setAddress("456 Oak Avenue");
        assertEquals("456 Oak Avenue", contact.getAddress());
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> 
            contact.setAddress("1234567890123456789012345678901")); // 31 chars
    }
}
