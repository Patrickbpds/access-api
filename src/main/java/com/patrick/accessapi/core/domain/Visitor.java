package com.patrick.accessapi.core.domain;

public class Visitor {
    private Long id;
    private String rg;
    private Long peopleId;

    public Visitor() {
    }

    public Visitor(Long id, String rg, Long peopleId) {
        this.id = id;
        this.rg = rg;
        this.peopleId = peopleId;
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

    public Long getPeopleId() {
        return peopleId;
    }

    public void setPeopleId(Long peopleId) {
        this.peopleId = peopleId;
    }
}
