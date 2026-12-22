
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.WorkOrderDAO;
import com.smartbuilding.dao.TechnicianDAO;

import com.smartbuilding.entity.WorkOrder;
import com.smartbuilding.entity.Technician;

import com.smartbuilding.exception.InvalidWorkOrderStatusException;
import com.smartbuilding.exception.TechnicianUnavailableException;

import com.smartbuilding.service.WorkOrderService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class WorkOrderServiceImpl implements WorkOrderService {

    private final WorkOrderDAO workOrderDAO;
    private final TechnicianDAO technicianDAO;

    public WorkOrderServiceImpl() {
        this.workOrderDAO = new WorkOrderDAO();
        this.technicianDAO = new TechnicianDAO();
    }

    public WorkOrderServiceImpl(
            WorkOrderDAO workOrderDAO,
            TechnicianDAO technicianDAO) {

        this.workOrderDAO = workOrderDAO;
        this.technicianDAO = technicianDAO;
    }

    // Add work order
    @Override
    public boolean addWorkOrder(WorkOrder workOrder)
            throws SQLException {

        if (workOrder == null) {
            return false;
        }

        workOrder.setStatus("OPEN");
        workOrder.setCreatedAt(LocalDateTime.now());

        return workOrderDAO.addWorkOrder(workOrder);
    }

    // View all work orders
    @Override
    public List<WorkOrder> getAllWorkOrders()
            throws SQLException {

        return workOrderDAO.getAllWorkOrders();
    }

    // Assign available technician using a database transaction
    @Override
    public boolean assignTechnician(
            int workOrderId,
            int technicianId)
            throws SQLException,
            TechnicianUnavailableException,
            InvalidWorkOrderStatusException {

        List<WorkOrder> workOrders =
                workOrderDAO.getAllWorkOrders();

        WorkOrder selectedOrder = null;

        for (WorkOrder order : workOrders) {

            if (order.getWorkOrderId() == workOrderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            throw new IllegalArgumentException(
                    "Work order not found.");
        }

        if (!"OPEN".equalsIgnoreCase(
                selectedOrder.getStatus())) {

            throw new InvalidWorkOrderStatusException(
                    "Only OPEN work orders can be assigned.");
        }

        List<Technician> technicians =
                technicianDAO.getAllTechnicians();

        Technician selectedTechnician = null;

        for (Technician technician : technicians) {

            if (technician.getTechnicianId() == technicianId) {
                selectedTechnician = technician;
                break;
            }
        }

        if (selectedTechnician == null
                || !"AVAILABLE".equalsIgnoreCase(
                        selectedTechnician.getAvailability())) {

            throw new TechnicianUnavailableException(
                    "Technician is not available for assignment.");
        }

        // Both database updates happen in one transaction
        boolean assigned =
                workOrderDAO.assignTechnicianTransaction(
                        workOrderId, technicianId);

        if (!assigned) {
            throw new TechnicianUnavailableException(
                    "Assignment failed. The work order or technician "
                    + "may have been updated by another operation.");
        }

        return true;
    }

    // Update work order status
    @Override
    public boolean updateWorkOrderStatus(
            int workOrderId,
            String status)
            throws SQLException,
            InvalidWorkOrderStatusException {

        List<WorkOrder> workOrders =
                workOrderDAO.getAllWorkOrders();

        WorkOrder selectedOrder = null;

        for (WorkOrder order : workOrders) {

            if (order.getWorkOrderId() == workOrderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            throw new InvalidWorkOrderStatusException(
                    "Work order not found.");
        }

        String currentStatus = selectedOrder.getStatus();

        // Only ASSIGNED -> CLOSED is allowed
        if ("ASSIGNED".equalsIgnoreCase(currentStatus)
                && "CLOSED".equalsIgnoreCase(status)) {

            if (selectedOrder.getTechnicianId() == null) {
                throw new InvalidWorkOrderStatusException(
                        "No technician is assigned to this work order.");
            }

            // Close order and release technician in one transaction
            return workOrderDAO.closeWorkOrderTransaction(
                    workOrderId,
                    selectedOrder.getTechnicianId());
        }

        throw new InvalidWorkOrderStatusException(
                "Invalid work-order transition. "
                + "Allowed lifecycle: OPEN -> ASSIGNED -> CLOSED.");
    }

    // Delete work order
    @Override
    public boolean deleteWorkOrder(int workOrderId)
            throws SQLException {

        return workOrderDAO.deleteWorkOrder(workOrderId);
    }
}
