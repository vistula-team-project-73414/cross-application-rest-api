package com.mapfungautsi.javacrud;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contacts")
public class ContactRestController {

    private final ContactService contactService;

    public ContactRestController(ContactService contactService) {
        this.contactService = contactService;
    }

    // GET /api/contacts
    // GET /api/contacts?name=John
    @GetMapping
    public List<Contact> getAllContacts(
            @RequestParam(required = false) String name) {

        if (name == null || name.isBlank()) {
            return contactService.getAllContacts();
        }

        return contactService.searchByName(name);
    }

    // GET /api/contacts/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Contact> getContact(@PathVariable Long id) {

        Contact contact = contactService.getContact(id);

        if (contact == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contact);
    }

    // POST /api/contacts
    @PostMapping
    public ResponseEntity<Contact> addContact(
            @RequestBody Contact contact) {

        Contact savedContact = contactService.addContact(contact);

        return ResponseEntity.status(201).body(savedContact);
    }

    // PUT /api/contacts/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Contact> updateContact(
            @PathVariable Long id,
            @RequestBody Contact contact) {

        Contact updatedContact =
                contactService.updateContact(id, contact);

        if (updatedContact == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedContact);
    }

    // DELETE /api/contacts/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {

        boolean deleted = contactService.deleteContact(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // GET /api/contacts/statistics
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {

        return Map.of(
                "totalCustomers", contactService.getTotalContacts(),
                "contributorStudentId", "73198"
        );
    }
}