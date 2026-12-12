package com.bloodbank.util;

public class Constants {
    public static final String[] BLOOD_GROUPS = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
    public static final int MIN_DONOR_AGE = 18;
    public static final int MAX_DONOR_AGE = 65;
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_USER = "user";
    /** A blood group with fewer units than this is flagged "Low" on the dashboard. */
    public static final int LOW_STOCK_THRESHOLD = 10;
}