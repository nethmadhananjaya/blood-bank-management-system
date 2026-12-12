package com.bloodbank.service;

import com.bloodbank.model.DashboardStats;
import com.bloodbank.model.DashboardStats.GroupRow;
import com.bloodbank.model.Donor;
import com.bloodbank.model.Inventory;
import com.bloodbank.model.Request;
import com.bloodbank.util.Constants;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Builds the dashboard summary from the donor, request and inventory services. */
public class DashboardService {
    private static final int RECENT_REQUEST_LIMIT = 5;

    private final DonorService donorService = new DonorService();
    private final RequestService requestService = new RequestService();
    private final InventoryService inventoryService = new InventoryService();

    public DashboardStats getStats() throws Exception {
        List<Donor> donors = donorService.getAllDonors();
        List<Request> requests = requestService.getAllRequests();
        List<Inventory> inventory = inventoryService.getAllInventory();

        // One row per known blood group, in the standard order
        Map<String, GroupRow> rows = new LinkedHashMap<>();
        for (String g : Constants.BLOOD_GROUPS) {
            rows.put(g, new GroupRow(g));
        }

        DashboardStats stats = new DashboardStats();

        // Donors
        stats.setTotalDonors(donors.size());
        for (Donor d : donors) {
            rowFor(rows, d.getBloodGroup()).addDonor();
        }

        // Requests
        int pending = 0, approved = 0, rejected = 0, pendingUnits = 0;
        for (Request r : requests) {
            String status = r.getStatus() == null ? "" : r.getStatus().trim();
            if ("Pending".equalsIgnoreCase(status)) {
                pending++;
                pendingUnits += r.getQuantity();
                rowFor(rows, r.getBloodGroup()).addPendingUnits(r.getQuantity());
            } else if ("Approved".equalsIgnoreCase(status)) {
                approved++;
            } else if ("Rejected".equalsIgnoreCase(status)) {
                rejected++;
            }
        }
        stats.setTotalRequests(requests.size());
        stats.setPendingRequests(pending);
        stats.setApprovedRequests(approved);
        stats.setRejectedRequests(rejected);
        stats.setPendingUnits(pendingUnits);

        List<Request> recent = new ArrayList<>(requests);
        recent.sort(Comparator
                .comparing(Request::getRequestDate, Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparing(Comparator.comparingInt(Request::getId).reversed()));
        stats.setRecentRequests(new ArrayList<>(recent.subList(0, Math.min(RECENT_REQUEST_LIMIT, recent.size()))));

        // Inventory
        int totalUnits = 0;
        for (Inventory inv : inventory) {
            rowFor(rows, inv.getBloodGroup()).addUnits(inv.getAvailableUnits());
            totalUnits += inv.getAvailableUnits();
        }
        stats.setTotalUnits(totalUnits);

        int maxUnits = 0;
        for (GroupRow row : rows.values()) {
            maxUnits = Math.max(maxUnits, row.getUnits());
        }
        // Scale bars so that a "low" group visibly looks low even if every group is low
        int scale = Math.max(maxUnits, Constants.LOW_STOCK_THRESHOLD * 2);

        int low = 0;
        for (GroupRow row : rows.values()) {
            row.setBarPercent(Math.round(row.getUnits() * 100f / scale));
            if (row.getUnits() == 0) {
                row.setStatus("Out of stock", "out");
                low++;
            } else if (row.getUnits() < Constants.LOW_STOCK_THRESHOLD) {
                row.setStatus("Low", "low");
                low++;
            }
        }
        stats.setLowStockGroups(low);
        stats.setGroupRows(new ArrayList<>(rows.values()));
        return stats;
    }

    private GroupRow rowFor(Map<String, GroupRow> rows, String group) {
        String key = group == null ? "Unknown" : group.trim().toUpperCase();
        return rows.computeIfAbsent(key, GroupRow::new);
    }
}
