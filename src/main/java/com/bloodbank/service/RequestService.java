package com.bloodbank.service;

import com.bloodbank.dao.IRequestDAO;
import com.bloodbank.dao.RequestDAO;
import com.bloodbank.model.Request;
import java.util.List;

public class RequestService {
    private IRequestDAO requestDAO = new RequestDAO();

    public void addRequest(Request request) throws Exception {
        if (request.getQuantity() <= 0) {
            throw new Exception("Quantity must be positive");
        }
        requestDAO.addRequest(request);
    }

    public void updateRequest(Request request) throws Exception {
        requestDAO.updateRequest(request);
    }

    public void deleteRequest(int id) throws Exception {
        requestDAO.deleteRequest(id);
    }

    public Request getRequestById(int id) throws Exception {
        return requestDAO.getRequestById(id);
    }

    public List<Request> getAllRequests() throws Exception {
        return requestDAO.getAllRequests();
    }
}