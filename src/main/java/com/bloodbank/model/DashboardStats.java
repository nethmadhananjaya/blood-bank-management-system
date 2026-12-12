package com.bloodbank.model;

import java.util.ArrayList;
import java.util.List;

/** Read-only summary of donors, requests and inventory shown on the dashboard. */
public class DashboardStats {

    /** One row of the "blood group overview" table. */
    public static class GroupRow {
        private final String group;
        private int donors;
        private int units;
        private int pendingUnits;
        private int barPercent;
        private String status = "OK";
        private String statusClass = "ok";

        public GroupRow(String group) { this.group = group; }

        public String getGroup() { return group; }
        public int getDonors() { return donors; }
        public int getUnits() { return units; }
        public int getPendingUnits() { return pendingUnits; }
        public int getBarPercent() { return barPercent; }
        public String getStatus() { return status; }
        public String getStatusClass() { return statusClass; }

        public void addDonor() { donors++; }
        public void addUnits(int u) { units += u; }
        public void addPendingUnits(int u) { pendingUnits += u; }
        public void setBarPercent(int p) { this.barPercent = p; }
        public void setStatus(String status, String statusClass) {
            this.status = status;
            this.statusClass = statusClass;
        }
    }

    private int totalDonors;
    private int totalRequests;
    private int pendingRequests;
    private int approvedRequests;
    private int rejectedRequests;
    private int pendingUnits;
    private int totalUnits;
    private int lowStockGroups;
    private List<GroupRow> groupRows = new ArrayList<>();
    private List<Request> recentRequests = new ArrayList<>();

    public int getTotalDonors() { return totalDonors; }
    public void setTotalDonors(int v) { this.totalDonors = v; }
    public int getTotalRequests() { return totalRequests; }
    public void setTotalRequests(int v) { this.totalRequests = v; }
    public int getPendingRequests() { return pendingRequests; }
    public void setPendingRequests(int v) { this.pendingRequests = v; }
    public int getApprovedRequests() { return approvedRequests; }
    public void setApprovedRequests(int v) { this.approvedRequests = v; }
    public int getRejectedRequests() { return rejectedRequests; }
    public void setRejectedRequests(int v) { this.rejectedRequests = v; }
    public int getPendingUnits() { return pendingUnits; }
    public void setPendingUnits(int v) { this.pendingUnits = v; }
    public int getTotalUnits() { return totalUnits; }
    public void setTotalUnits(int v) { this.totalUnits = v; }
    public int getLowStockGroups() { return lowStockGroups; }
    public void setLowStockGroups(int v) { this.lowStockGroups = v; }
    public List<GroupRow> getGroupRows() { return groupRows; }
    public void setGroupRows(List<GroupRow> v) { this.groupRows = v; }
    public List<Request> getRecentRequests() { return recentRequests; }
    public void setRecentRequests(List<Request> v) { this.recentRequests = v; }

    // Percentages for the request-status bar (0-100)
    public int getPendingPct()  { return pct(pendingRequests); }
    public int getApprovedPct() { return pct(approvedRequests); }
    public int getRejectedPct() { return pct(rejectedRequests); }

    private int pct(int part) {
        return totalRequests == 0 ? 0 : Math.round(part * 100f / totalRequests);
    }
}
