package com.pa;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AadhaarController {

	@Autowired
	AadhaarRepo ar;
	 
	@PostMapping("/insert")
	public String saveAadhaar(@RequestBody Aadhaar ad) {
		ar.save(ad);
		return "Aadhaar data saved";
	}
	
	@PutMapping("/update")
	public String updateAadhaar(@RequestBody Aadhaar ad) {
		ar.save(ad);
		return "changes saved";
	}
	
	@PatchMapping("/update1/{aid}")
	public String updateAadhaarNumber(@RequestBody Aadhaar adh,@PathVariable int aid) {
		Optional<Aadhaar> ad= ar.findById(aid);
		if(ad.isPresent()) {
			Aadhaar aadhaar=ad.get();
			aadhaar.setAnum(adh.getAnum());
			ar.save(aadhaar);
		}
		else {
			return "invalid aadhaar id";
		}
		return "Aadhaar number changed";
	}
	
	@GetMapping("/fetch")
	public List<Aadhaar> fetchAllAadhaar(){
		return ar.findAll();
	}
	
	@DeleteMapping("/delete/{aid}")
	public String deleteAadhaar(@PathVariable int aid) {
		ar.deleteById(aid);
		return "Data Deleted";
	}
}