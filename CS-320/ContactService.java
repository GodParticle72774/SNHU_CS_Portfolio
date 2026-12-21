/*
 * Author: Mark Andrew Brannan
 * Course: CS-320 Software Test Automation & QA
 * Assignment: Project One
 */
package Contact;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    // Store contacts in memory keyed by unique contact ID
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        // Reject null contacts before accessing the contact ID
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
        // Enforce unique contact IDs across the map
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists: " + contact.getContactId());
        }
        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        // Verify the ID is non-null and exists before removing
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
        contacts.remove(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {
        // Look up the existing contact and delegate validation to setFirstName
        getExistingContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        // Look up the existing contact and delegate validation to setLastName
        getExistingContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        // Look up the existing contact and delegate validation to setPhone
        getExistingContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        // Look up the existing contact and delegate validation to setAddress
        getExistingContact(contactId).setAddress(address);
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    private Contact getExistingContact(String contactId) {
        // Shared lookup helper to ensure the target contact exists
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
        return contacts.get(contactId);
    }
}
