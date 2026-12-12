package com.bloodbank.dao;

import com.bloodbank.model.Donor;
import java.util.List;

public interface IDonorDAO {
    void addDonor(Donor donor) throws Exception;
    void updateDonor(Donor donor) throws Exception;
    void deleteDonor(int id) throws Exception;
    Donor getDonorById(int id) throws Exception;
    List<Donor> getAllDonors() throws Exception;
    List<Donor> searchByBloodGroup(String bloodGroup) throws Exception;
}