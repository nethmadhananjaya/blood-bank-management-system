package com.bloodbank.model;

import java.util.Date;

public class Request {
    private int id;
    private String recipientName;
    private String bloodGroup;
    private int quantity;
    private Date requestDate;
    private String status;

    public Request() {}
    public Request(int id, String recipientName, String bloodGroup, int quantity, Date requestDate, String status) {
        this.id = id;
        this.recipientName = recipientName;
        this.bloodGroup = bloodGroup;
        this.quantity = quantity;
        this.requestDate = requestDate;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Date getRequestDate() { return requestDate; }
    public void setRequestDate(Date requestDate) { this.requestDate = requestDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}