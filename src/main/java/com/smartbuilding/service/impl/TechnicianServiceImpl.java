
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.TechnicianDAO;
import com.smartbuilding.entity.Technician;
import com.smartbuilding.service.TechnicianService;
import java.sql.SQLException;
import java.util.List;

public class TechnicianServiceImpl implements TechnicianService {

    private final TechnicianDAO dao = new TechnicianDAO();

    @Override
    public boolean addTechnician(Technician technician) throws SQLException {
        return dao.addTechnician(technician);
    }

    @Override
    public List<Technician> getAllTechnicians() throws SQLException {
        return dao.getAllTechnicians();
    }

    @Override
    public boolean updateTechnician(Technician technician)
            throws SQLException {
        return dao.updateTechnician(technician);
    }

    @Override
    public boolean deleteTechnician(int technicianId) throws SQLException {
        return dao.deleteTechnician(technicianId);
    }
}
