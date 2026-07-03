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
public class PersonController {

	@Autowired
	PersonRepo pr;
	
	@Autowired
	AadhaarRepo ar;
	
	@PostMapping("/add/{aid}")
	public String savePerson(@RequestBody Person p, @PathVariable int aid) {
		Optional<Aadhaar> ad= ar.findById(aid);
		if(ad.isPresent()) {
			Aadhaar aadhaar=ad.get();
			p.setAd(aadhaar);
			pr.save(p);
		}
		else {
			return "invalid id";
		}
		return "Person data saved";
	}
	
	@PutMapping("/change")
	public String updatePerson(@RequestBody Person p1) {
		pr.save(p1);
		return "changes saved";
	}
	
	@PatchMapping("/change1/{pid}")
	public String updatePersonName(@RequestBody Person p2,@PathVariable int pid) {
		Optional<Person> person= pr.findById(pid);
		if(person.isPresent()) {
			Person ps=person.get();
			ps.setName(p2.getName());
			pr.save(ps);
		}
		else {
			return "invalid person id";
		}
		return "name changed successfully";
	}
	
	@GetMapping("/read")
	public List<Person> fetchAllPerson(){
		return pr.findAll();
	}
	
	@DeleteMapping("/remove/{pid}")
	public String deletePerson(@PathVariable int pid) {
		pr.deleteById(pid);
		return "data deleted";
	}
	
}
