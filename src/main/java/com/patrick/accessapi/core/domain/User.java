package com.patrick.accessapi.core.domain;

public class User{
    private Long id;
    private String email;
    private String password;
    private Boolean admin;
    private People people;

    public User() {
    }

    public User(Long id, String email, String password, Boolean admin, People people) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.admin = admin;
        this.people = people;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }

    public People getPeople() {
        return people;
    }

    public void setPeople(People people) {
        this.people = people;
    }
}
