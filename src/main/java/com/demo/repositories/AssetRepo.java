package com.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Asset;

public interface AssetRepo extends JpaRepository<Asset, Long>{

}
