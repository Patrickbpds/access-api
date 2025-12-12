package com.patrick.accessapi.core.domain;

import java.time.LocalDateTime;

public class Visit {
    private Long id;
    private LocalDateTime dateTime;
    private Long visitorId;
    private Long residentId;

    public Visit() {
    }

    public Visit(Long id, LocalDateTime dateTime, Long visitorId, Long residentId) {
        this.id = id;
        this.dateTime = dateTime;
        this.visitorId = visitorId;
        this.residentId = residentId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public Long getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(Long visitorId) {
        this.visitorId = visitorId;
    }

    public Long getResidentId() {
        return residentId;
    }

    public void setResidentId(Long residentId) {
        this.residentId = residentId;
    }
}
