package com.tevin.authservice.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * Represents a single user record stored in XML.
 */
@XmlRootElement(name = "user")
public class User {

    private String username;
    private String password;
    private String email;

    @XmlElement
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @XmlElement
    public String getPassword() {
        return password;
    }

    /**
     * NOTE: Passwords are stored in plain text for academic purposes only.
     * In real systems, passwords must be hashed.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    @XmlElement
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
