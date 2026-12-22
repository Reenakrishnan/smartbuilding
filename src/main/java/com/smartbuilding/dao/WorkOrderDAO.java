
package com.smartbuilding.dao;

import com.smartbuilding.entity.WorkOrder;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkOrderDAO {

    // Create a new work order
    public boolean addWorkOrder(WorkOrder workOrder)
            throws SQLException {

        String sql = "INSERT INTO work_order "
                + "(device_id, technician_id, title, description, "
                + "priority, status, created_at, assigned_at, closed_at) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, workOrder.getDeviceId());

            if (workOrder.getTechnicianId() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, workOrder.getTechnicianId());
            }

            ps.setString(3, workOrder.getTitle());
            ps.setString(4, workOrder.getDescription());
            ps.setString(5, workOrder.getPriority());
            ps.setString(6, workOrder.getStatus());

            setTimestamp(ps, 7, workOrder.getCreatedAt());
            setTimestamp(ps, 8, workOrder.getAssignedAt());
            setTimestamp(ps, 9, workOrder.getClosedAt());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all work orders
    public List<WorkOrder> getAllWorkOrders()
            throws SQLException {

        List<WorkOrder> workOrders = new ArrayList<>();

        String sql = "SELECT * FROM work_order "
                + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                WorkOrder workOrder = new WorkOrder();

                workOrder.setWorkOrderId(
                        rs.getInt("work_order_id"));

                workOrder.setDeviceId(
                        rs.getInt("device_id"));

                int technicianId = rs.getInt("technician_id");

                workOrder.setTechnicianId(
                        rs.wasNull() ? null : technicianId);

                workOrder.setTitle(rs.getString("title"));
                workOrder.setDescription(rs.getString("description"));
                workOrder.setPriority(rs.getString("priority"));
                workOrder.setStatus(rs.getString("status"));

                Timestamp created = rs.getTimestamp("created_at");

                if (created != null) {
                    workOrder.setCreatedAt(
                            created.toLocalDateTime());
                }

                Timestamp assigned = rs.getTimestamp("assigned_at");

                if (assigned != null) {
                    workOrder.setAssignedAt(
                            assigned.toLocalDateTime());
                }

                Timestamp closed = rs.getTimestamp("closed_at");

                if (closed != null) {
                    workOrder.setClosedAt(
                            closed.toLocalDateTime());
                }

                workOrders.add(workOrder);
            }
        }

        return workOrders;
    }

    // Update work order status
    public boolean updateWorkOrderStatus(
            int workOrderId, String status)
            throws SQLException {

        String sql = "UPDATE work_order "
                + "SET status=? WHERE work_order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, workOrderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Original assignment method retained for compatibility
    public boolean assignTechnician(
            int workOrderId, int technicianId)
            throws SQLException {

        String sql = "UPDATE work_order "
                + "SET technician_id=?, status='ASSIGNED', "
                + "assigned_at=NOW() "
                + "WHERE work_order_id=? AND status='OPEN'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, technicianId);
            ps.setInt(2, workOrderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Transaction: assign technician and mark BUSY
    public boolean assignTechnicianTransaction(
            int workOrderId, int technicianId)
            throws SQLException {

        String orderSql = "UPDATE work_order "
                + "SET technician_id=?, status='ASSIGNED', "
                + "assigned_at=NOW() "
                + "WHERE work_order_id=? AND status='OPEN'";

        String technicianSql = "UPDATE technician "
                + "SET availability='BUSY' "
                + "WHERE technician_id=? "
                + "AND availability='AVAILABLE'";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int orderUpdated;

                try (PreparedStatement ps =
                             con.prepareStatement(orderSql)) {

                    ps.setInt(1, technicianId);
                    ps.setInt(2, workOrderId);

                    orderUpdated = ps.executeUpdate();
                }

                if (orderUpdated != 1) {
                    con.rollback();
                    return false;
                }

                int technicianUpdated;

                try (PreparedStatement ps =
                             con.prepareStatement(technicianSql)) {

                    ps.setInt(1, technicianId);

                    technicianUpdated = ps.executeUpdate();
                }

                if (technicianUpdated != 1) {
                    con.rollback();
                    return false;
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Transaction: close work order and update technician availability
    public boolean closeWorkOrderTransaction(
            int workOrderId, int technicianId)
            throws SQLException {

        String orderSql = "UPDATE work_order "
                + "SET status='CLOSED', closed_at=NOW() "
                + "WHERE work_order_id=? "
                + "AND status='ASSIGNED' "
                + "AND technician_id=?";

        String technicianSql = "UPDATE technician "
                + "SET availability = CASE "
                + "WHEN EXISTS ("
                + "SELECT 1 FROM work_order "
                + "WHERE technician_id=? "
                + "AND status='ASSIGNED'"
                + ") THEN 'BUSY' "
                + "ELSE 'AVAILABLE' END "
                + "WHERE technician_id=?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int orderUpdated;

                try (PreparedStatement ps =
                             con.prepareStatement(orderSql)) {

                    ps.setInt(1, workOrderId);
                    ps.setInt(2, technicianId);

                    orderUpdated = ps.executeUpdate();
                }

                if (orderUpdated != 1) {
                    con.rollback();
                    return false;
                }

                int technicianUpdated;

                try (PreparedStatement ps =
                             con.prepareStatement(technicianSql)) {

                    ps.setInt(1, technicianId);
                    ps.setInt(2, technicianId);

                    technicianUpdated = ps.executeUpdate();
                }

                if (technicianUpdated != 1) {
                    con.rollback();
                    return false;
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Delete a work order
    public boolean deleteWorkOrder(int workOrderId)
            throws SQLException {

        String sql = "DELETE FROM work_order "
                + "WHERE work_order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, workOrderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert LocalDateTime into SQL Timestamp
    private void setTimestamp(
            PreparedStatement ps,
            int index,
            java.time.LocalDateTime value)
            throws SQLException {

        if (value == null) {
            ps.setNull(index, Types.TIMESTAMP);
        } else {
            ps.setTimestamp(
                    index, Timestamp.valueOf(value));
        }
    }
}
