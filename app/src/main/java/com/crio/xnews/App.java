package com.crio.xnews;

import java.util.List;
import java.util.Objects;

public class App {
    
    private String userId;
    private String name;
    private String email;
    private String country;
    private String language;

    // Constructor
    public App(String userId, String name, String email, String country, String language) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.country = country;
        this.language = language;
    }

    // Default Constructor
    public App() {}

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "UserPreference{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", country='" + country + '\'' +
                ", language='" + language + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        App that = (App) o;
        return Objects.equals(userId, that.userId) && Objects.equals(name, that.name) && Objects.equals(email, that.email) && Objects.equals(country, that.country) && Objects.equals(language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, name, email, country, language);
    }

    public static List<UserPreference> readUserPreferences(String testFilePath) {
        return null;
    }
}
