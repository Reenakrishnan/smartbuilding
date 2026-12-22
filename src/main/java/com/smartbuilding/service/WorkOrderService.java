
package com.smartbuilding.service;

import com.smartbuilding.entity.WorkOrder;
import com.smartbuilding.exception.InvalidWorkOrderStatusException;
import com.smartbuilding.exception.TechnicianUnavailableException;

import java.sql.SQLException;
import java.util.List;

public interface WorkOrderService {

    boolean addWorkOrder(WorkOrder workOrder)
            throws SQLException;

    List<WorkOrder> getAllWorkOrders()
            throws SQLException;

    boolean updateWorkOrderStatus(int workOrderId, String status)
            throws SQLException, InvalidWorkOrderStatusException;

    boolean assignTechnician(int workOrderId, int technicianId)
            throws SQLException,
                   TechnicianUnavailableException,
                   InvalidWorkOrderStatusException;

    boolean deleteWorkOrder(int workOrderId)
            throws SQLException;
}
