package com.bloodbank.service;

import com.bloodbank.dao.DonorDAO;
import com.bloodbank.dao.IDonorDAO;
import com.bloodbank.model.Donor;
import com.bloodbank.util.Constants;
import java.util.List;

public class DonorService {
    private IDonorDAO donorDAO = new DonorDAO();

    public void addDonor(Donor donor) throws Exception {
        if (donor.getAge() < Constants.MIN_DONOR_AGE || donor.getAge() > Constants.MAX_DONOR_AGE) {
            throw new Exception("Donor age must be between " + Constants.MIN_DONOR_AGE + " and " + Constants.MAX_DONOR_AGE);
        }
        donorDAO.addDonor(donor);
    }

    public void updateDonor(Donor donor) throws Exception {
        donorDAO.updateDonor(donor);
    }

    public void deleteDonor(int id) throws Exception {
        donorDAO.deleteDonor(id);
    }

    public Donor getDonorById(int id) throws Exception {
        return donorDAO.getDonorById(id);
    }

    public List<Donor> getAllDonors() throws Exception {
        return donorDAO.getAllDonors();
    }

    public List<Donor> searchByBloodGroup(String bloodGroup) throws Exception {
        return donorDAO.searchByBloodGroup(bloodGroup);
    }
}