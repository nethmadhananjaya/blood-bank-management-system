package com.bloodbank.service;

import com.bloodbank.dao.IInventoryDAO;
import com.bloodbank.dao.InventoryDAO;
import com.bloodbank.model.Inventory;
import java.util.List;

public class InventoryService {
    private IInventoryDAO inventoryDAO = new InventoryDAO();

    public void updateInventory(Inventory inventory) throws Exception {
        if (inventory.getAvailableUnits() < 0) {
            throw new Exception("Available units cannot be negative");
        }
        inventoryDAO.updateInventory(inventory);
    }

    public void updateAllInventory(List<Inventory> items) throws Exception {
        for (Inventory inv : items) {
            if (inv.getAvailableUnits() < 0) {
                throw new Exception("Available units cannot be negative (" + inv.getBloodGroup() + ")");
            }
        }
        inventoryDAO.updateInventoryBatch(items);
    }

    public Inventory getInventoryByBloodGroup(String bloodGroup) throws Exception {
        return inventoryDAO.getInventoryByBloodGroup(bloodGroup);
    }

    public List<Inventory> getAllInventory() throws Exception {
        return inventoryDAO.getAllInventory();
    }
}