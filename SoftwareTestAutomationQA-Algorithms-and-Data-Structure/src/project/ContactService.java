package project;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ContactService extends BaseService<Contact> {
    private final NameTrie nameTrie = new NameTrie();

    public void addNewContact(String id, String firstName, String lastName, String phone, String address) {
        Contact contactToAdd = new Contact(id, firstName, lastName, phone, address);
        super.addItem(contactToAdd.getContactID(), contactToAdd);

        nameTrie.insert(firstName, id);
        nameTrie.insert(lastName, id);
    }

    public void deleteContact(String id) {
        Contact existing = super.getRequiredItem(id);
        super.deleteItem(id);

        nameTrie.remove(existing.getFirstName(), id);
        nameTrie.remove(existing.getLastName(), id);
    }

    public void updateFirstName(String id, String data) {
        Contact contact = getRequiredItem(id);
        String oldFirstName = contact.getFirstName();
        contact.setFirstName(data);

        if (!oldFirstName.equalsIgnoreCase(contact.getLastName())) {
            nameTrie.remove(oldFirstName, id);
        }
        nameTrie.insert(data, id);
    }

    public void updateLastName(String id, String data) {
        Contact contact = getRequiredItem(id);
        String oldLastName = contact.getLastName();
        contact.setLastName(data);

        if (!oldLastName.equalsIgnoreCase(contact.getFirstName())) {
            nameTrie.remove(oldLastName, id);
        }
        nameTrie.insert(data, id);
    }

    public void updatePhone(String id, String data) {
        getRequiredItem(id).setPhone(data);
    }

    public void updateAddress(String id, String data) {
        getRequiredItem(id).setAddress(data);
    }

    public List<Contact> searchByNamePrefix(String prefix) {
        if (prefix == null || prefix.trim().isEmpty()) {
            throw new IllegalArgumentException("Search prefix cannot be null or blank");
        }
        Set<String> matchingIds = nameTrie.searchPrefix(prefix.trim());
        List<Contact> results = new ArrayList<>(matchingIds.size());
        for (String id : matchingIds) {
            Contact contact = getItem(id);
            if (contact != null) {
                results.add(contact);
            }
        }
        return results;
    }
}
