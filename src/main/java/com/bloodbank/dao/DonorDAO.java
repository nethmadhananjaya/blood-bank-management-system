package com.bloodbank.dao;

import com.bloodbank.model.Donor;
import com.bloodbank.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DonorDAO implements IDonorDAO {

    private static final String INSERT_SQL =
            "INSERT INTO donors (name, age, blood_group, phone, email, address, last_donation) VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE donors SET name = ?, age = ?, blood_group = ?, phone = ?, email = ?, address = ?, last_donation = ? WHERE id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM donors WHERE id = ?";

    private static final String SELECT_BY_ID =
            "SELECT id, name, age, blood_group, phone, email, address, last_donation FROM donors WHERE id = ?";

    private static final String SELECT_ALL =
            "SELECT id, name, age, blood_group, phone, email, address, last_donation FROM donors";

    private static final String SELECT_BY_GROUP =
            "SELECT id, name, age, blood_group, phone, email, address, last_donation FROM donors WHERE blood_group = ?";

    @Override
    public void addDonor(Donor donor) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getBloodGroup());
            ps.setString(4, donor.getPhone());
            ps.setString(5, donor.getEmail());
            ps.setString(6, donor.getAddress());
            ps.setDate(7, toSqlDate(donor.getLastDonation()));

            ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error adding donor: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateDonor(Donor donor) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getBloodGroup());
            ps.setString(4, donor.getPhone());
            ps.setString(5, donor.getEmail());
            ps.setString(6, donor.getAddress());
            ps.setDate(7, toSqlDate(donor.getLastDonation()));
            ps.setInt(8, donor.getId());

            ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error updating donor: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteDonor(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error deleting donor: " + e.getMessage(), e);
        }
    }

    @Override
    public Donor getDonorById(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        } catch (Exception e) {
            throw new Exception("Error fetching donor: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Donor> getAllDonors() throws Exception {
        List<Donor> donors = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL)) {

            while (rs.next()) {
                donors.add(mapRow(rs));
            }
            return donors;
        } catch (Exception e) {
            throw new Exception("Error fetching all donors: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Donor> searchByBloodGroup(String bloodGroup) throws Exception {
        List<Donor> donors = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_GROUP)) {

            ps.setString(1, bloodGroup);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    donors.add(mapRow(rs));
                }
            }
            return donors;
        } catch (Exception e) {
            throw new Exception("Error searching donors: " + e.getMessage(), e);
        }
    }

    private static Date toSqlDate(java.util.Date d) {
        return (d == null) ? null : new Date(d.getTime());
    }

    private static Donor mapRow(ResultSet rs) throws Exception {
        return new Donor(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("blood_group"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("address"),
                rs.getDate("last_donation")
        );
    }
}