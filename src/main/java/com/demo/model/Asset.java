package com.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "assets")
public class Asset {

		@Id
		@Column
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		
		@Column
		private String assetName;
		
		
		@Column
		private String serialNumber;
		
		
		@Column
		private LocalDate purchaseDate;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getAssetName() {
			return assetName;
		}

		public void setAssetName(String assetName) {
			this.assetName = assetName;
		}

		public String getSerialNumber() {
			return serialNumber;
		}

		public void setSerialNumber(String serialNumber) {
			this.serialNumber = serialNumber;
		}

		public LocalDate getPurchaseDate() {
			return purchaseDate;
		}

		public void setPurchaseDate(LocalDate purchaseDate) {
			this.purchaseDate = purchaseDate;
		}

		public Asset() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Asset(Long id, String assetName, String serialNumber, LocalDate purchaseDate) {
			super();
			this.id = id;
			this.assetName = assetName;
			this.serialNumber = serialNumber;
			this.purchaseDate = purchaseDate;
		}
		
		
		
		

}
