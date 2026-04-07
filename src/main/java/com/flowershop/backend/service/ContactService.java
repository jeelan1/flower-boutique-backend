package com.flowershop.backend.service;

import com.flowershop.backend.entity.Contact;
import com.flowershop.backend.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired(required = false)
    private EmailService emailService;

    public Contact saveContact(Contact contact) {
        if (contact.getName() == null || contact.getName().isBlank())
            throw new RuntimeException("Name is required");
        if (contact.getEmail() == null || contact.getEmail().isBlank())
            throw new RuntimeException("Email is required");
        if (contact.getMessage() == null || contact.getMessage().isBlank())
            throw new RuntimeException("Message is required");

        Contact saved = contactRepository.save(contact);

        if (emailService != null) {
            emailService.sendContactNotification(contact.getName(), contact.getEmail(), contact.getMessage());
        }

        return saved;
    }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
}
