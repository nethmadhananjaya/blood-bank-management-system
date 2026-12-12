package com.bloodbank.controller;

import com.bloodbank.model.Donor;
import com.bloodbank.service.DonorService;
import com.bloodbank.util.Constants;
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

@WebServlet("/donor")
public class DonorServlet extends HttpServlet {
    private DonorService donorService = new DonorService();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("list".equals(action)) {
                List<Donor> donors = donorService.getAllDonors();
                req.setAttribute("donors", donors);
                RequestDispatcher rd = req.getRequestDispatcher("/listDonors.jsp");
                rd.forward(req, res);
            } else if ("search".equals(action)) {
                String bloodGroup = req.getParameter("bloodGroup");
                List<Donor> donors = donorService.searchByBloodGroup(bloodGroup);
                req.setAttribute("donors", donors);
                RequestDispatcher rd = req.getRequestDispatcher("/listDonors.jsp");
                rd.forward(req, res);
            } else if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Donor donor = donorService.getDonorById(id);
                req.setAttribute("donor", donor);
                RequestDispatcher rd = req.getRequestDispatcher("/donorForm.jsp");
                rd.forward(req, res);
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                donorService.deleteDonor(id);
                res.sendRedirect("donor?action=list");
            } else if ("new".equals(action)) {
                RequestDispatcher rd = req.getRequestDispatcher("/donorForm.jsp");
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
            Donor donor = new Donor();
            donor.setName(req.getParameter("name"));
            donor.setAge(Integer.parseInt(req.getParameter("age")));
            donor.setBloodGroup(req.getParameter("bloodGroup"));
            donor.setPhone(req.getParameter("phone"));
            donor.setEmail(req.getParameter("email"));
            donor.setAddress(req.getParameter("address"));
            String dateStr = req.getParameter("lastDonation");
            Date lastDonation = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            donor.setLastDonation(lastDonation);

            if ("add".equals(action)) {
                donorService.addDonor(donor);
            } else if ("update".equals(action)) {
                donor.setId(Integer.parseInt(req.getParameter("id")));
                donorService.updateDonor(donor);
            }
            res.sendRedirect("donor?action=list");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            RequestDispatcher rd = req.getRequestDispatcher("/donorForm.jsp");
            rd.forward(req, res);
        }
    }
}