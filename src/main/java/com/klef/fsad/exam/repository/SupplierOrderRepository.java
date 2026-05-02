package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.SupplierOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for SupplierOrder entity.
 * Provides CRUD operations out-of-the-box via Spring Data JPA.
 */
@Repository
public interface SupplierOrderRepository extends JpaRepository<SupplierOrder, Long> {
    // Custom queries can be added here if needed
}
