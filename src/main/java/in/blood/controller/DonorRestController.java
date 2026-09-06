package in.blood.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.blood.dto.DonorRequest;
import in.blood.dto.DonorResponse;
import in.blood.service.DonorService;
import jakarta.validation.Valid;

@RestController
public class DonorRestController {

	@Autowired
	private DonorService service;
	
	@PostMapping(value="/donor/save",produces="application/json",consumes="application/json")
	public ResponseEntity<DonorResponse> saveDonorData(@Valid @RequestBody DonorRequest donor) {
		DonorResponse dr=service.saveDonor(donor);
		return new ResponseEntity<>(dr,HttpStatus.CREATED);
	}
	
	@GetMapping(value="/donor/alldonor",produces="application/json")
	public ResponseEntity<List<DonorResponse>> findAllDonor() {		
		List<DonorResponse> listD=service.getAllDonor();
		return new ResponseEntity<>(listD,HttpStatus.OK);
	}
	
	@GetMapping(value="/donor/id/{id}",produces="application/json")
	public ResponseEntity<DonorResponse> findBtId(@PathVariable Integer id){
        DonorResponse donor=service.getDonorById(id);
		return new ResponseEntity<>(donor,HttpStatus.OK);
	}
	
	@PutMapping(value="/donor/update/{id}",produces="application/json",consumes="application/json")
	public ResponseEntity<DonorResponse> update(@PathVariable Integer id,@RequestBody @Valid DonorRequest dr) {
		DonorResponse donor=service.updateDonor(id,dr);
		return new ResponseEntity<>(donor,HttpStatus.OK);
	}
	
	@DeleteMapping("/donor/delete/{id}")
	public ResponseEntity<Void> deleteDonor(@PathVariable Integer id) {
		service.deleteDonorById(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping(value="donor/bloodgroup",produces="application/json")
	public ResponseEntity<List<DonorResponse>> getDonorByBlood(@RequestParam String blood){
		List<DonorResponse> list=service.getDonorBloodeGroup(blood);
		return new ResponseEntity<>(list,HttpStatus.OK);
	}
	
	@GetMapping(value="/donor/{city}/{blood}",produces="application/json")
	public ResponseEntity<List<DonorResponse>> DonorByCityAndBlood(@PathVariable String city,@PathVariable String blood){
		List<DonorResponse> list=service.getDonorByCityAndBlood(city,blood);
		return new ResponseEntity<>(list,HttpStatus.OK);
	}
	
	@GetMapping(value="/donor/city/{city}",produces="application/json")
	public ResponseEntity<List<DonorResponse>> DonorByCity(@PathVariable String city){
		List<DonorResponse> list=service.getDonorByCity(city);
		return new ResponseEntity<>(list,HttpStatus.OK);
	}
}
