
package com.smartbuilding.service;

import com.smartbuilding.dao.WorkOrderDAO;
import com.smartbuilding.dao.TechnicianDAO;
import com.smartbuilding.entity.WorkOrder;
import com.smartbuilding.entity.Technician;
import com.smartbuilding.exception.InvalidWorkOrderStatusException;
import com.smartbuilding.exception.TechnicianUnavailableException;
import com.smartbuilding.service.impl.WorkOrderServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WorkOrderServiceTest {

    private WorkOrderDAO workOrderDAO;
    private TechnicianDAO technicianDAO;
    private WorkOrderServiceImpl workOrderService;

    @BeforeEach
    void setUp() {
        workOrderDAO = mock(WorkOrderDAO.class);
        technicianDAO = mock(TechnicianDAO.class);

        workOrderService = new WorkOrderServiceImpl(
                workOrderDAO, technicianDAO
        );
    }

    private WorkOrder createWorkOrder(String status) {
        WorkOrder workOrder = new WorkOrder();

        workOrder.setWorkOrderId(10);
        workOrder.setDeviceId(1);
        workOrder.setTitle("Sensor Repair");
        workOrder.setDescription("Repair temperature sensor");
        workOrder.setPriority("HIGH");
        workOrder.setStatus(status);
        workOrder.setCreatedAt(LocalDateTime.now());

        return workOrder;
    }

    private Technician createTechnician(int id, String availability) {
        Technician technician = new Technician();

        technician.setTechnicianId(id);
        technician.setTechnicianName("Arun Kumar");
        technician.setAvailability(availability);

        return technician;
    }

    @Test
    void testAddWorkOrder() throws Exception {

        WorkOrder workOrder = createWorkOrder(null);

        when(workOrderDAO.addWorkOrder(workOrder)).thenReturn(true);

        boolean result = workOrderService.addWorkOrder(workOrder);

        assertTrue(result);
        assertEquals("OPEN", workOrder.getStatus());
        assertNotNull(workOrder.getCreatedAt());

        verify(workOrderDAO).addWorkOrder(workOrder);
    }

    @Test
    void testGetAllWorkOrders() throws Exception {

        List<WorkOrder> workOrders = Arrays.asList(
                createWorkOrder("OPEN"),
                createWorkOrder("ASSIGNED")
        );

        when(workOrderDAO.getAllWorkOrders()).thenReturn(workOrders);

        List<WorkOrder> result = workOrderService.getAllWorkOrders();

        assertEquals(2, result.size());
        assertEquals("OPEN", result.get(0).getStatus());

        verify(workOrderDAO).getAllWorkOrders();
    }

    @Test
    void testAssignTechnicianSuccessfully() throws Exception {

        WorkOrder workOrder = createWorkOrder("OPEN");
        Technician technician = createTechnician(1, "AVAILABLE");

        when(workOrderDAO.getAllWorkOrders())
                .thenReturn(Collections.singletonList(workOrder));

        when(technicianDAO.getAllTechnicians())
                .thenReturn(Collections.singletonList(technician));

        when(workOrderDAO.assignTechnicianTransaction(10, 1))
                .thenReturn(true);

        boolean result = workOrderService.assignTechnician(10, 1);

        assertTrue(result);

        verify(workOrderDAO).assignTechnicianTransaction(10, 1);
    }

    @Test
    void testAssignUnavailableTechnician() throws Exception {

        WorkOrder workOrder = createWorkOrder("OPEN");
        Technician technician = createTechnician(1, "BUSY");

        when(workOrderDAO.getAllWorkOrders())
                .thenReturn(Collections.singletonList(workOrder));

        when(technicianDAO.getAllTechnicians())
                .thenReturn(Collections.singletonList(technician));

        assertThrows(
                TechnicianUnavailableException.class,
                () -> workOrderService.assignTechnician(10, 1)
        );

        verify(workOrderDAO, never())
                .assignTechnicianTransaction(10, 1);
    }

    @Test
    void testAssignTechnicianToNonOpenWorkOrder() throws Exception {

        WorkOrder workOrder = createWorkOrder("ASSIGNED");

        when(workOrderDAO.getAllWorkOrders())
                .thenReturn(Collections.singletonList(workOrder));

        assertThrows(
                InvalidWorkOrderStatusException.class,
                () -> workOrderService.assignTechnician(10, 1)
        );

        verify(workOrderDAO, never())
                .assignTechnicianTransaction(10, 1);
    }

    @Test
    void testCloseWorkOrderSuccessfully() throws Exception {

        WorkOrder workOrder = createWorkOrder("ASSIGNED");
        workOrder.setTechnicianId(1);

        Technician technician = createTechnician(1, "BUSY");

        when(workOrderDAO.getAllWorkOrders())
                .thenReturn(Collections.singletonList(workOrder));

        when(technicianDAO.getAllTechnicians())
                .thenReturn(Collections.singletonList(technician));

        when(workOrderDAO.closeWorkOrderTransaction(10, 1))
                .thenReturn(true);

        boolean result = workOrderService.updateWorkOrderStatus(10, "CLOSED");

        assertTrue(result);

        verify(workOrderDAO).closeWorkOrderTransaction(10, 1);
    }

    @Test
    void testDeleteWorkOrder() throws Exception {

        when(workOrderDAO.deleteWorkOrder(10)).thenReturn(true);

        boolean result = workOrderService.deleteWorkOrder(10);

        assertTrue(result);

        verify(workOrderDAO).deleteWorkOrder(10);
    }
}
