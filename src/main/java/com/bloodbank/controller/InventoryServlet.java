package com.bloodbank.controller;

import com.bloodbank.model.Inventory;
import com.bloodbank.service.InventoryService;
import com.bloodbank.util.Constants;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@WebServlet("/inventory")
public class InventoryServlet extends HttpServlet {
    /** Each number box on the page is named units_<bloodGroup>, e.g. units_A+ */
    private static final String UNITS_PREFIX = "units_";

    private InventoryService inventoryService = new InventoryService();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("flash") != null) {
            req.setAttribute("message", session.getAttribute("flash"));
            session.removeAttribute("flash");
        }
        showInventory(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            String single = req.getParameter("singleGroup");
            String message;

            if (single != null && !single.isEmpty()) {
                // The small "Update" button on one row
                int units = parseUnits(req.getParameter(UNITS_PREFIX + single), single);
                inventoryService.updateInventory(new Inventory(checkGroup(single), units));
                message = "Updated " + single + " to " + units + " units.";
            } else {
                // The big "Update All" button: every row in one transaction
                List<Inventory> updates = new ArrayList<>();
                for (Map.Entry<String, String[]> e : req.getParameterMap().entrySet()) {
                    if (e.getKey().startsWith(UNITS_PREFIX)) {
                        String group = e.getKey().substring(UNITS_PREFIX.length());
                        updates.add(new Inventory(checkGroup(group), parseUnits(e.getValue()[0], group)));
                    }
                }
                if (updates.isEmpty()) {
                    throw new Exception("No inventory values were submitted.");
                }
                inventoryService.updateAllInventory(updates);
                message = "Inventory updated for all " + updates.size() + " blood groups.";
            }

            req.getSession().setAttribute("flash", message);
            res.sendRedirect("inventory");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            showInventory(req, res);
        }
    }

    private void showInventory(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            req.setAttribute("inventories", inventoryService.getAllInventory());
            RequestDispatcher rd = req.getRequestDispatcher("/inventory.jsp");
            rd.forward(req, res);
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            RequestDispatcher rd = req.getRequestDispatcher("/error.jsp");
            rd.forward(req, res);
        }
    }

    private static int parseUnits(String value, String group) throws Exception {
        try {
            return Integer.parseInt(value == null ? "" : value.trim());
        } catch (NumberFormatException ex) {
            throw new Exception("Please enter a whole number of units for " + group + ".");
        }
    }

    private static String checkGroup(String group) throws Exception {
        if (!Arrays.asList(Constants.BLOOD_GROUPS).contains(group)) {
            throw new Exception("Unknown blood group: " + group);
        }
        return group;
    }
}
