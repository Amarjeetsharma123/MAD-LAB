package com.example.mca_p13;

import androidx.annotation.NonNull;

public class User {
    String name, email, password;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    @NonNull
    @Override
    public String toString() {
        return name + "," + email + "," + password;
    }

    public static User fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 3) {
            return new User(parts[0], parts[1], parts[2]);
        }
        return null;
    }
}
