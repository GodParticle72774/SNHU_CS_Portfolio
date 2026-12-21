/*
 * Author: Mark Andrew Brannan
 * Course: CS-320 Software Test Automation & QA
 * Assignment: Project One
 */
package Contact;

public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        // Reject null IDs or IDs longer than 10 characters
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID: must be non-null and at most 10 characters.");
        }
        // Store final ID and reuse setters to validate the remaining fields
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        // Reject null first names or names longer than 10 characters
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name: must be non-null and at most 10 characters.");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        // Reject null last names or names longer than 10 characters
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name: must be non-null and at most 10 characters.");
        }
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        // Require a non-null phone string with exactly 10 numeric digits
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number: must be non-null and exactly 10 digits.");
        }
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        // Reject null addresses or addresses longer than 30 characters
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address: must be non-null and at most 30 characters.");
        }
        this.address = address;
    }
}
