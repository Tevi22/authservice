package com.tevin.authservice.service;

import com.tevin.authservice.model.User;
import com.tevin.authservice.model.Users;
import com.tevin.authservice.util.XmlUtil;
import jakarta.xml.bind.JAXBException;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Handles authentication and registration logic.
 * NOTE:
 * Passwords are stored in plain text for academic demonstration purposes.
 * In production systems, passwords should be hashed using BCrypt or Argon2.
 */
@Service
public class UserService {

    /**
     * Validates username and password against XML.
     */
    public boolean authenticate(String username, String password) throws JAXBException {
        Users users = XmlUtil.readUsers();
        return users.getUsers().stream()
                .anyMatch(u -> u.getUsername().equals(username)
                        && u.getPassword().equals(password));
    }

    /**
     * Registers a new user if username does not exist.
     */
    public boolean register(User newUser) throws JAXBException {
        Users users = XmlUtil.readUsers();

        Optional<User> existing = users.getUsers().stream()
                .filter(u -> u.getUsername().equals(newUser.getUsername()))
                .findFirst();

        if (existing.isPresent()) {
            return false;
        }

        users.getUsers().add(newUser);
        XmlUtil.writeUsers(users);
        return true;
    }
}
