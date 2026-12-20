package com.mapfungautsi.javacrud;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends VerticalLayout {

    private final ContactService contactService;

    private final Grid<Contact> grid =
            new Grid<>(Contact.class, false);

    private final TextField nameField = new TextField("Name");
    private final TextField emailField = new TextField("Email");

    private Contact selectedContact;

    public MainView(ContactService contactService) {

        this.contactService = contactService;

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        add(new H2("Contact Management System"));

        nameField.setRequired(true);
        emailField.setRequired(true);

        grid.addColumn(Contact::getName).setHeader("Name");
        grid.addColumn(Contact::getEmail).setHeader("Email");
        grid.setWidthFull();

        Button addButton =
                new Button("Add Contact", event -> addContact());

        Button updateButton =
                new Button("Update Contact", event -> updateContact());

        Button deleteButton =
                new Button("Delete Contact", event -> deleteContact());

        Button clearButton =
                new Button("Clear", event -> clearForm());

        grid.asSingleSelect().addValueChangeListener(event -> {

            selectedContact = event.getValue();

            if (selectedContact != null) {
                nameField.setValue(selectedContact.getName());
                emailField.setValue(selectedContact.getEmail());
            }
        });

        HorizontalLayout form =
                new HorizontalLayout(nameField, emailField);

        form.setAlignItems(Alignment.END);

        HorizontalLayout buttons =
                new HorizontalLayout(
                        addButton,
                        updateButton,
                        deleteButton,
                        clearButton
                );

        add(form, buttons, grid);

        refreshGrid();
    }

    private void addContact() {

        if (!validForm()) return;

        Contact contact = new Contact(
                null,
                nameField.getValue().trim(),
                emailField.getValue().trim()
        );

        contactService.addContact(contact);

        refreshGrid();
        clearForm();

        Notification.show("Contact added successfully!");
    }

    private void updateContact() {

        if (selectedContact == null) {
            Notification.show("Select a contact to update");
            return;
        }

        if (!validForm()) return;

        Contact updated = new Contact(
                selectedContact.getId(),
                nameField.getValue().trim(),
                emailField.getValue().trim()
        );

        contactService.updateContact(
                selectedContact.getId(),
                updated
        );

        refreshGrid();
        clearForm();

        Notification.show("Contact updated successfully!");
    }

    private void deleteContact() {

        if (selectedContact == null) {
            Notification.show("Select a contact to delete");
            return;
        }

        contactService.deleteContact(selectedContact.getId());

        refreshGrid();
        clearForm();

        Notification.show("Contact deleted successfully!");
    }

    private boolean validForm() {

        if (nameField.getValue().isBlank()
                || emailField.getValue().isBlank()) {

            Notification.show("Please enter both name and email");
            return false;
        }

        return true;
    }

    private void refreshGrid() {
        grid.setItems(contactService.getAllContacts());
    }

    private void clearForm() {

        selectedContact = null;
        grid.asSingleSelect().clear();

        nameField.clear();
        emailField.clear();
    }
}