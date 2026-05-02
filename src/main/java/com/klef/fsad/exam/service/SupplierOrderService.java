package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import java.util.List;

/**
 * Service interface defining the business operations for SupplierOrder.
 */
public interface SupplierOrderService {

    /**
     * Add / persist a new SupplierOrder.
     *
     * @param order the SupplierOrder to save (ID must be provided by caller)
     * @return saved SupplierOrder
     */
    SupplierOrder addSupplierOrder(SupplierOrder order);

    /**
     * Retrieve all SupplierOrders from the database.
     *
     * @return list of all SupplierOrder records
     */
    List<SupplierOrder> getAllSupplierOrders();

    /**
     * Retrieve a single SupplierOrder by its ID.
     *
     * @param id the SupplierOrder ID
     * @return the matching SupplierOrder, or null if not found
     */
    SupplierOrder getSupplierOrderById(Long id);
}
