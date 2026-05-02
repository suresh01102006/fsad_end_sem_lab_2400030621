package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for SupplierOrder operations.
 *
 * Base URL : /api/supplierorders
 *
 * Endpoints
 * ---------
 * POST /api/supplierorders/add          – Add a new SupplierOrder
 * GET  /api/supplierorders/all          – Retrieve all SupplierOrders
 * GET  /api/supplierorders/{id}         – Retrieve a SupplierOrder by ID
 */
@RestController
@RequestMapping("/api/supplierorders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // ---------------------------------------------------------------
    //  1. POST – Add SupplierOrder
    // ---------------------------------------------------------------

    /**
     * Add a new SupplierOrder.
     *
     * Request Body (JSON):
     * {
     *   "supplierOrderId": 1001,       <- MUST be provided, non-null
     *   "name": "Order Alpha",
     *   "orderDate": "2026-05-02",
     *   "status": "PENDING",
     *   "supplierName": "ABC Suppliers",
     *   "totalAmount": 5000.00,
     *   "quantity": 50,
     *   "remarks": "Urgent order"
     * }
     */
    @PostMapping("/add")
    public ResponseEntity<?> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            SupplierOrder saved = supplierOrderService.addSupplierOrder(supplierOrder);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("SupplierOrder added successfully with ID: " + saved.getSupplierOrderId());
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add SupplierOrder: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    //  2. GET – View all SupplierOrders
    // ---------------------------------------------------------------

    /**
     * Retrieve all SupplierOrders from the database.
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllSupplierOrders() {
        try {
            List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
            if (orders.isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.NO_CONTENT)
                        .body("No SupplierOrders found.");
            }
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to retrieve SupplierOrders: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    //  3. GET – View SupplierOrder by ID
    // ---------------------------------------------------------------

    /**
     * Retrieve a specific SupplierOrder by its ID.
     *
     * @param id the SupplierOrder ID (path variable)
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        try {
            SupplierOrder order = supplierOrderService.getSupplierOrderById(id);
            if (order == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("SupplierOrder with ID " + id + " not found.");
            }
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to retrieve SupplierOrder: " + e.getMessage());
        }
    }
}
