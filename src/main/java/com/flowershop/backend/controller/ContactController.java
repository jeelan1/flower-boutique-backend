package com.flowershop.backend.controller;

import com.flowershop.backend.entity.Contact;
import com.flowershop.backend.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin
public class ContactController {

    @Autowired
    private ContactService contactService;

    // 👉 Submit contact form
    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return contactService.saveContact(contact);
    }

    // 👉 View all messages (admin)
    @GetMapping
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }
}