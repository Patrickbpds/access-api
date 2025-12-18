package com.patrick.accessapi.core.domain;

public class Visitor {
    private Long id;
    private String rg;
    private People people;

    public Visitor() {
    }

    public Visitor(Long id, String rg, People people) {
        this.id = id;
        this.rg = rg;
        this.people = people;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public People getPeople() {
        return people;
    }

    public void setPeople(People people) {
        this.people = people;
    }
}
