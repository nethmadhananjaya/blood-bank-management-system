package com.bloodbank.dao;

import com.bloodbank.model.Request;
import java.util.List;

public interface IRequestDAO {
    void addRequest(Request request) throws Exception;
    void updateRequest(Request request) throws Exception;
    void deleteRequest(int id) throws Exception;
    Request getRequestById(int id) throws Exception;
    List<Request> getAllRequests() throws Exception;
}