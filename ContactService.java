import java.util.HashMap;
import java.util.Map;

public class ContactService {
    // In-memory data structure
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null || contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact already exists or is null");
        }
        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.remove(contactId);
    }

    public void updateContact(String contactId, String firstName, String lastName, String phone, String address) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }

        Contact contactToUpdate = contacts.get(contactId);

        // Update fields if they are not null (assuming you only update what is provided, 
        // though your Contact class will catch if they pass invalid data)
        if (firstName != null) { contactToUpdate.setFirstName(firstName); }
        if (lastName != null) { contactToUpdate.setLastName(lastName); }
        if (phone != null) { contactToUpdate.setPhone(phone); }
        if (address != null) { contactToUpdate.setAddress(address); }
    }

    // Helper method strictly for testing purposes
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}