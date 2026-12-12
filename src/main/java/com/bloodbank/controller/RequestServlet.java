package com.bloodbank.controller;

import com.bloodbank.model.Request;
import com.bloodbank.service.RequestService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/request")
public class RequestServlet extends HttpServlet {
    private RequestService requestService = new RequestService();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("list".equals(action)) {
                List<Request> requests = requestService.getAllRequests();
                req.setAttribute("requests", requests);
                RequestDispatcher rd = req.getRequestDispatcher("/listRequests.jsp");
                rd.forward(req, res);
            } else if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Request request = requestService.getRequestById(id);
                req.setAttribute("request", request);
                RequestDispatcher rd = req.getRequestDispatcher("/requestForm.jsp");
                rd.forward(req, res);
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                requestService.deleteRequest(id);
                res.sendRedirect("request?action=list");
            } else if ("new".equals(action)) {
                RequestDispatcher rd = req.getRequestDispatcher("/requestForm.jsp");
                rd.forward(req, res);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            RequestDispatcher rd = req.getRequestDispatcher("/error.jsp");
            rd.forward(req, res);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            Request request = new Request();
            request.setRecipientName(req.getParameter("recipientName"));
            request.setBloodGroup(req.getParameter("bloodGroup"));
            request.setQuantity(Integer.parseInt(req.getParameter("quantity")));
            String dateStr = req.getParameter("requestDate");
            Date requestDate = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            request.setRequestDate(requestDate);
            request.setStatus(req.getParameter("status"));

            if ("add".equals(action)) {
                requestService.addRequest(request);
            } else if ("update".equals(action)) {
                request.setId(Integer.parseInt(req.getParameter("id")));
                requestService.updateRequest(request);
            }
            res.sendRedirect("request?action=list");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            RequestDispatcher rd = req.getRequestDispatcher("/requestForm.jsp");
            rd.forward(req, res);
        }
    }
}