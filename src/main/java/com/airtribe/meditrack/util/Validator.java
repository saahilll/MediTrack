package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Validator {

    public static void validateAge(int age) throws InvalidDataException {
        if (age < 0 || age > 120) {
            throw new InvalidDataException("Age must be between 0 and 120.");
        }
    }

    public static void validateName(String name) throws InvalidDataException {
        if (name == null || name.trim().length() < 2) {
            throw new InvalidDataException("Name must be at least 2 characters long.");
        }
    }

    public static void validateContact(String contact) throws InvalidDataException {
        if (contact == null || contact.length() < 10) {
            throw new InvalidDataException("Contact number is invalid.");
        }
    }
}