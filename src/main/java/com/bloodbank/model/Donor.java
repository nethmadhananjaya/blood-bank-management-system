package com.bloodbank.model;

import java.util.Date;

public class Donor {
    private int id;
    private String name;
    private int age;
    private String bloodGroup;
    private String phone;
    private String email;
    private String address;
    private Date lastDonation;

    public Donor() {}
    public Donor(int id, String name, int age, String bloodGroup, String phone, String email, String address, Date lastDonation) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.lastDonation = lastDonation;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Date getLastDonation() { return lastDonation; }
    public void setLastDonation(Date lastDonation) { this.lastDonation = lastDonation; }
}