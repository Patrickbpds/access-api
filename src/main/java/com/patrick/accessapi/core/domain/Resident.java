package com.patrick.accessapi.core.domain;

public class Resident {
    private Long id;
    private String cpf;
    private String address;
    private String phone;
    private People people;

    public Resident() {
    }

    public Resident(Long id, String cpf, String address, String phone, People people) {
        this.id = id;
        this.cpf = cpf;
        this.address = address;
        this.phone = phone;
        this.people = people;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public People getPeople() {
        return people;
    }

    public void setPeople(People people) {
        this.people = people;
    }
}
