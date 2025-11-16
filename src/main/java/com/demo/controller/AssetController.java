package com.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Asset;
import com.demo.services.AssetService;



@RestController
public class AssetController {
	

	
	//	USING AUTOWIRED ANNOTATION
//	@Autowired
//	private AssetService assetService;
	
	
	
    // Dependency Injection via Constructor (Best Practice)
    // Ensures immutability and easier unit testing.
	
	
	
    private final AssetService assetService;
	
	public AssetController(AssetService assetService) {
		this.assetService = assetService;
	}
	
	
	
	
	//	CREATE(POST)
    // Endpoint: POST /assets
    // Accepts JSON input and creates a new Asset record.
    // @RequestBody maps incoming JSON -> Asset object.
	
	
//	The @RequestBody annotation tells Spring Boot to perform a critical task:
//		It automatically converts the JSON data sent in the HTTP request body into a usable Java object named asset.

//		In simple words:
//  	Imagine a client (like a mobile app) wants to send you the details for a new item (an "Asset"), structured as a JSON message:

//	Without @RequestBody, you'd have to write complex code to read that raw text, parse the JSON, and manually extract "Laptop" and "SN12345".
	
	
	
	@PostMapping("/post")
	public Asset createAsset(@RequestBody Asset asset) {
		return assetService.saveAsset(asset);
	}
	
	
	
//	@RequestBody does all that work for you instantly. It acts as an automatic translator:
//	It intercepts the incoming JSON data.
//	It translates that structured data into a ready-to-use Java Asset object.
//	The createAsset method then receives that complete asset object and can immediately use it to save the data to a database (via assetService.saveAsset(asset)).
	
	
	
	//	READ(GET BY ID)
	
	
	//	@PathVariable :-
	
//	“@PathVariable is used to capture dynamic values from the URL. 
//	Whatever value appears in the path placeholder—for example {id}—is extracted and passed directly into the controller method as a parameter. 
//	This allows the backend to process requests like fetching, updating, or deleting a specific record based on the ID present in the URL.”
	
	
//	Shorter Version (if they ask again)

//“It picks values directly from the URL path and injects them into the method parameters.”
	
	
	// "Whatever is written in {id} part of the URL will be extracted and then passed into the method as the value of id."
	//	The value goes from {id} → method parameter id → service method id.
	
	
	@GetMapping("/get/{id}")
	public Asset getAsset(@PathVariable Long id) {
		return assetService.getAssetById(id);
	}
	
	
	
	
	
	//	READ(GET ALL)
	
	
	@GetMapping("/get")
	public List<Asset> getAllAssets(){
		return assetService.getAllAssets();
	}
	
	
	
	
	//	UPDATE(PUT)
	
	
	
	// UPDATE RESPONSE DTO
    public static class UpdateResponse {
        private String message;
        private Asset asset;

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Asset getAsset() {
            return asset;
        }

        public void setAsset(Asset asset) {
            this.asset = asset;
        }
    }

	
	
	
	
	
    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateResponse> updateAsset(
            @PathVariable Long id,
            @RequestBody Asset asset) {

        Asset updated = assetService.updateAsset(id, asset);

        UpdateResponse response = new UpdateResponse();
        response.setMessage("Asset updated successfully");
        response.setAsset(updated);

        return ResponseEntity.ok(response);
    }
    


	
	
	
	
	
	//	DELETE
	
	@DeleteMapping("/delete/{id}")
	public String deleteAsset(@PathVariable Long id) {
		assetService.deleteAsset(id);
		return "Asset deleted Successfully";
	}
}
