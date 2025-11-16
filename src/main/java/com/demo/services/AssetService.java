package com.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.Asset;
import com.demo.repositories.AssetRepo;



@Service
public class AssetService {
	
	@Autowired
	private AssetRepo assetRepository;
	
	
	
//	CREATE (POST)
//	 Creates a new Asset record in the database.
//   Delegates persistence to JPA's save() method.
	
	
	public Asset saveAsset(Asset asset) {
		return assetRepository.save(asset);
	}
	
	
	
	
	
	//	READ (GET ALL)
	//	Fetches and returns all asset records from the database.
	
	public  List<Asset> getAllAssets(){
		return assetRepository.findAll();
	}
	
	
	
	
	
	//	READ (GET BY ID)
	//	Retrieves a single asset by its ID.
	//  If not found, throws a runtime exception.
	//  This ensures the calling layer gets a clear failure signal.
	
	
	public Asset getAssetById(Long id) {
		return assetRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Asset not found with id:- " + id));
	}
	
	
	
	
	
	
	//	UPDATE 
	
	
	public Asset updateAsset(long id, Asset updatedAsset) {
		
		
		//	STEP 1:- Fetch existing asset
		Asset asset  = getAssetById(id);
		
		
		
		//	STEP 2:- Update fields
		
		asset.setAssetName(updatedAsset.getAssetName());
	    asset.setSerialNumber(updatedAsset.getSerialNumber());
	    asset.setPurchaseDate(updatedAsset.getPurchaseDate());
		
	    
	    //	STEP 3:- SAVE UPDATED ASSET
	    
	    return assetRepository.save(asset);
		
		
	}
	
	
	
	
	
	
	
	//		DELETE BY ID
	
	
	
	public void deleteAsset(Long id) {
		getAssetById(id);
		
		
		assetRepository.deleteById(id);
	}
	
	

}
