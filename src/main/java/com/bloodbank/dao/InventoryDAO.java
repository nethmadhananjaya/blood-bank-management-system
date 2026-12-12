package com.bloodbank.dao;

import com.bloodbank.model.Inventory;
import com.bloodbank.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAO implements IInventoryDAO {

    private static final String UPSERT_SQL =
            "INSERT INTO inventory (blood_group, available_units) VALUES (?, ?) ON DUPLICATE KEY UPDATE available_units = ?";

    private static final String SELECT_BY_GROUP =
            "SELECT blood_group, available_units FROM inventory WHERE blood_group = ?";

    private static final String SELECT_ALL =
            "SELECT blood_group, available_units FROM inventory";

    @Override
    public void updateInventory(Inventory inventory) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPSERT_SQL)) {

            ps.setString(1, inventory.getBloodGroup());
            ps.setInt(2, inventory.getAvailableUnits());
            ps.setInt(3, inventory.getAvailableUnits());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Error updating inventory: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateInventoryBatch(List<Inventory> items) throws Exception {
        try (Connection conn = DBUtil.getConnection()) {
            boolean oldAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(UPSERT_SQL)) {
                for (Inventory inv : items) {
                    ps.setString(1, inv.getBloodGroup());
                    ps.setInt(2, inv.getAvailableUnits());
                    ps.setInt(3, inv.getAvailableUnits());
                    ps.addBatch();
                }
                ps.executeBatch();
                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(oldAutoCommit);
            }
        } catch (Exception e) {
            throw new Exception("Error updating inventory: " + e.getMessage(), e);
        }
    }

    @Override
    public Inventory getInventoryByBloodGroup(String bloodGroup) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_GROUP)) {

            ps.setString(1, bloodGroup);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Inventory(
                            rs.getString("blood_group"),
                            rs.getInt("available_units")
                    );
                }
                return null;
            }

        } catch (Exception e) {
            throw new Exception("Error fetching inventory by blood group: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Inventory> getAllInventory() throws Exception {
        List<Inventory> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL)) {

            while (rs.next()) {
                list.add(new Inventory(
                        rs.getString("blood_group"),
                        rs.getInt("available_units")
                ));
            }
            return list;

        } catch (Exception e) {
            throw new Exception("Error fetching all inventory: " + e.getMessage(), e);
        }
    }
}