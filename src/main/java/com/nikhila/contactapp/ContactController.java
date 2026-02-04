package com.nikhila.contactapp;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin
public class ContactController {

    @PostMapping("/submit")
    public String submitForm(@RequestBody Map<String, String> data) {

        String name = data.get("name");
        String message = data.get("message");

        return "Thank you " + name + "! Your message was received successfully.";
    }
}
