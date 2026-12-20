package com.mapfungautsi.javacrud;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    private final List<Contact> contacts = new ArrayList<>();
    private Long nextId = 1L;

    public ContactService() {

        contacts.add(
                new Contact(
                        nextId++,
                        "Priveledge 73402",
                        "73402@example.com"
                )
        );

        contacts.add(
                new Contact(
                        nextId++,
                        "John Brown",
                        "john@example.com"
                )
        );
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }

    public Contact getContact(Long id) {

        for (Contact contact : contacts) {

            if (contact.getId().equals(id)) {
                return contact;
            }
        }

        return null;
    }

    public Contact addContact(Contact contact) {

        contact.setId(nextId++);
        contacts.add(contact);

        return contact;
    }

    public Contact updateContact(Long id, Contact updatedContact) {

        Contact existing = getContact(id);

        if (existing == null) {
            return null;
        }

        existing.setName(updatedContact.getName());
        existing.setEmail(updatedContact.getEmail());

        return existing;
    }

    public boolean deleteContact(Long id) {

        Contact existing = getContact(id);

        if (existing == null) {
            return false;
        }

        contacts.remove(existing);

        return true;
    }

    public List<Contact> searchByName(String name) {

        List<Contact> result = new ArrayList<>();

        for (Contact contact : contacts) {

            if (contact.getName()
                    .toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(contact);
            }
        }

        return result;
    }

    public int getTotalContacts() {
        return contacts.size();
    }
}