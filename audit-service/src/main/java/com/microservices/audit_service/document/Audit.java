package com.microservices.audit_service.document;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "audits")
public class Audit {

    @Id
    private String id;

    @Field("user_id")
    private String userId;
    private String action;
    private String resource;
    private String details;
    private LocalDateTime timestamp;

    public Audit(String id, String userId, String action, String resource, String details, LocalDateTime timestamp) {
        this.id = id;
        this.userId = userId;
        this.action = action;
        this.resource = resource;
        this.details = details;
        this.timestamp = timestamp;
    }
    
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getAction() {
        return action;
    }
    public void setAction(String action) {
        this.action = action;
    }
    public String getResource() {
        return resource;
    }
    public void setResource(String resource) {
        this.resource = resource;
    }
    public String getDetails() {
        return details;
    }
    public void setDetails(String details) {
        this.details = details;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    
}
