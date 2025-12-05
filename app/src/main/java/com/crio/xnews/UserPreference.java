package com.crio.xnews;

import java.util.Objects;

public class UserPreference {
    
    private String userId;
    private String name;
    private String email;
    private String country;
    private String language;
    private String query;
    private String sortBy;

    // Constructor
    public UserPreference(String userId, String name, String email, String country, String language, String query, String sortBy) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.country = country;
        this.language = language;
        this.query = query;
        this.sortBy = sortBy;
    }

    // Default Constructor
    public UserPreference() {}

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
    
    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }
    
    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    @Override
    public String toString() {
        return "UserPreference{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", country='" + country + '\'' +
                ", language='" + language + '\'' +
                ", query='" + query + '\'' +
                ", sortBy='" + sortBy + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserPreference that = (UserPreference) o;
        return Objects.equals(userId, that.userId) && Objects.equals(name, that.name) && Objects.equals(email, that.email) && Objects.equals(country, that.country) && Objects.equals(language, that.language) && Objects.equals(query, that.query) && Objects.equals(sortBy, that.sortBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, name, email, country, language, query, sortBy);
    }
}
