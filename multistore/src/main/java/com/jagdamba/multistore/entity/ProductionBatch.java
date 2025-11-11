package com.jagdamba.multistore.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "productionbatchs")
public class ProductionBatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long storeId;
    private String batchNo;
    private Long productId;
    private java.time.Instant batchDate = java.time.Instant.now();
    private Double totalOutputQty;
    private String uom;
    private Long createdBy;
    @Lob
    private String notes;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getStoreId() {
		return storeId;
	}
	public void setStoreId(Long storeId) {
		this.storeId = storeId;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public java.time.Instant getBatchDate() {
		return batchDate;
	}
	public void setBatchDate(java.time.Instant batchDate) {
		this.batchDate = batchDate;
	}
	public Double getTotalOutputQty() {
		return totalOutputQty;
	}
	public void setTotalOutputQty(Double totalOutputQty) {
		this.totalOutputQty = totalOutputQty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public Long getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
}