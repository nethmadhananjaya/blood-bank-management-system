package com.bloodbank.dao;

import com.bloodbank.model.Inventory;
import java.util.List;

public interface IInventoryDAO {
    void updateInventory(Inventory inventory) throws Exception;
    /** Updates several blood groups in one transaction (all or nothing). */
    void updateInventoryBatch(List<Inventory> items) throws Exception;
    Inventory getInventoryByBloodGroup(String bloodGroup) throws Exception;
    List<Inventory> getAllInventory() throws Exception;
}