package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entity representing a Supplier Order.
 * NOTE: supplierOrderId is manually provided by the client – it is NOT auto-generated.
 */
@Entity
@Table(name = "supplier_orders")
public class SupplierOrder {

    /** Manually provided primary key – must NOT be null. */
    @Id
    @Column(name = "supplier_order_id", nullable = false)
    private Long supplierOrderId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "supplier_name", length = 150)
    private String supplierName;

    @Column(name = "total_amount")
    private Double totalAmount;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "remarks", length = 500)
    private String remarks;

    // ----------------------------------------------------------------
    //  Constructors
    // ----------------------------------------------------------------

    public SupplierOrder() {}

    public SupplierOrder(Long supplierOrderId, String name, LocalDate orderDate,
                         String status, String supplierName, Double totalAmount,
                         Integer quantity, String remarks) {
        this.supplierOrderId = supplierOrderId;
        this.name            = name;
        this.orderDate       = orderDate;
        this.status          = status;
        this.supplierName    = supplierName;
        this.totalAmount     = totalAmount;
        this.quantity        = quantity;
        this.remarks         = remarks;
    }

    // ----------------------------------------------------------------
    //  Getters & Setters
    // ----------------------------------------------------------------

    public Long getSupplierOrderId()              { return supplierOrderId; }
    public void setSupplierOrderId(Long id)       { this.supplierOrderId = id; }

    public String getName()                       { return name; }
    public void setName(String name)              { this.name = name; }

    public LocalDate getOrderDate()               { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public String getStatus()                     { return status; }
    public void setStatus(String status)          { this.status = status; }

    public String getSupplierName()               { return supplierName; }
    public void setSupplierName(String s)         { this.supplierName = s; }

    public Double getTotalAmount()                { return totalAmount; }
    public void setTotalAmount(Double d)          { this.totalAmount = d; }

    public Integer getQuantity()                  { return quantity; }
    public void setQuantity(Integer q)            { this.quantity = q; }

    public String getRemarks()                    { return remarks; }
    public void setRemarks(String r)              { this.remarks = r; }
}
