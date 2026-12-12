package com.bloodbank.dao;

import com.bloodbank.model.Request;
import com.bloodbank.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RequestDAO implements IRequestDAO {

    private static final String INSERT_SQL =
            "INSERT INTO requests (recipient_name, blood_group, quantity, request_date, status) VALUES (?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE requests SET recipient_name = ?, blood_group = ?, quantity = ?, request_date = ?, status = ? WHERE id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM requests WHERE id = ?";

    private static final String SELECT_BY_ID =
            "SELECT id, recipient_name, blood_group, quantity, request_date, status FROM requests WHERE id = ?";

    private static final String SELECT_ALL =
            "SELECT id, recipient_name, blood_group, quantity, request_date, status FROM requests";

    @Override
    public void addRequest(Request request) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setString(1, request.getRecipientName());
            ps.setString(2, request.getBloodGroup());
            ps.setInt(3, request.getQuantity());
            ps.setDate(4, toSqlDate(request.getRequestDate()));
            ps.setString(5, request.getStatus());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Error adding request: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateRequest(Request request) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, request.getRecipientName());
            ps.setString(2, request.getBloodGroup());
            ps.setInt(3, request.getQuantity());
            ps.setDate(4, toSqlDate(request.getRequestDate()));
            ps.setString(5, request.getStatus());
            ps.setInt(6, request.getId());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Error updating request: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteRequest(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Error deleting request: " + e.getMessage(), e);
        }
    }

    @Override
    public Request getRequestById(int id) throws Exception {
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
            throw new Exception("Error fetching request by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Request> getAllRequests() throws Exception {
        List<Request> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;

        } catch (Exception e) {
            throw new Exception("Error fetching all requests: " + e.getMessage(), e);
        }
    }

    private static Date toSqlDate(java.util.Date d) {
        return (d == null) ? null : new Date(d.getTime());
    }

    private static Request mapRow(ResultSet rs) throws Exception {
        return new Request(
                rs.getInt("id"),
                rs.getString("recipient_name"),
                rs.getString("blood_group"),
                rs.getInt("quantity"),
                rs.getDate("request_date"),
                rs.getString("status")
        );
    }
}