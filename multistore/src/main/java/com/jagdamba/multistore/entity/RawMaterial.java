package com.jagdamba.multistore.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rawmaterials")
public class RawMaterial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long storeId;
    private String name;
    private String category;
    private String unit;
    private Long hsnId;
    private java.time.Instant createdAt = java.time.Instant.now();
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public Long getHsnId() {
		return hsnId;
	}
	public void setHsnId(Long hsnId) {
		this.hsnId = hsnId;
	}
	public java.time.Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(java.time.Instant createdAt) {
		this.createdAt = createdAt;
	}
}