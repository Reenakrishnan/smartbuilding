
package com.smartbuilding.service;

import com.smartbuilding.entity.Technician;
import java.sql.SQLException;
import java.util.List;

public interface TechnicianService {
    boolean addTechnician(Technician technician) throws SQLException;
    List<Technician> getAllTechnicians() throws SQLException;
    boolean updateTechnician(Technician technician) throws SQLException;
    boolean deleteTechnician(int technicianId) throws SQLException;
}
