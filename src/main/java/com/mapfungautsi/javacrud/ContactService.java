package com.mapfungautsi.javacrud;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public Contact getContact(Long id) {
        return contactRepository.findById(id).orElse(null);
    }

    public Contact addContact(Contact contact) {
        contact.setId(null);
        return contactRepository.save(contact);
    }

    public Contact updateContact(Long id, Contact updatedContact) {

        Contact existing = getContact(id);

        if (existing == null) {
            return null;
        }

        existing.setName(updatedContact.getName());
        existing.setEmail(updatedContact.getEmail());

        return contactRepository.save(existing);
    }

    public boolean deleteContact(Long id) {

        if (!contactRepository.existsById(id)) {
            return false;
        }

        contactRepository.deleteById(id);
        return true;
    }

    public List<Contact> searchByName(String name) {
        return contactRepository.findByNameContainingIgnoreCase(name);
    }

    public int getTotalContacts() {
        return Math.toIntExact(contactRepository.count());
    }
}