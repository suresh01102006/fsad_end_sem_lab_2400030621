package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for SupplierOrder business logic.
 */
@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    /**
     * Saves the SupplierOrder to the database.
     * The caller MUST provide a non-null supplierOrderId.
     */
    @Override
    public SupplierOrder addSupplierOrder(SupplierOrder order) {
        if (order.getSupplierOrderId() == null) {
            throw new IllegalArgumentException("SupplierOrder ID must be provided manually and cannot be null.");
        }
        return supplierOrderRepository.save(order);
    }

    /**
     * Returns all SupplierOrders stored in the database.
     */
    @Override
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }

    /**
     * Returns a specific SupplierOrder by ID, or null if not found.
     */
    @Override
    public SupplierOrder getSupplierOrderById(Long id) {
        return supplierOrderRepository.findById(id).orElse(null);
    }
}
