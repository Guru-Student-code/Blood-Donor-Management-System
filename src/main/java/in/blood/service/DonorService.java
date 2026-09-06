package in.blood.service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.blood.dto.DonorRequest;
import in.blood.dto.DonorResponse;
import in.blood.entity.Donor;
import in.blood.exception.DonorNotFoundException;
import in.blood.repository.DonorRepository;

@Service
public class DonorService {

	@Autowired
	private DonorRepository donorRepo;
	
	public DonorResponse saveDonor(DonorRequest dr) {
		Donor donor=new Donor(dr);
		Donor newDonor=donorRepo.save(donor);
		return new DonorResponse(newDonor);
	}
	
	public List<DonorResponse> getAllDonor(){
		 List<Donor> list=donorRepo.findAll();
		 List<DonorResponse> listdr= new LinkedList<>();
		 for(Donor donor : list) {
			 listdr.add(new DonorResponse(donor));
		 }
		return listdr;
	}
	
	public DonorResponse getDonorById(Integer id) {
		Optional<Donor> donor=donorRepo.findById(id);
		if(donor.isEmpty()) {
			throw new DonorNotFoundException("Donor not Found with Id : "+id);
		}
		
		return new DonorResponse(donor.get());
	}
	
	public DonorResponse updateDonor(Integer id,DonorRequest dr) {
		Optional<Donor> don=donorRepo.findById(id);
		if(don.isEmpty()) {
			throw new DonorNotFoundException("Donor not Found With Id : "+id );
		}
	    Donor donor=don.get();
	    
	    donor.setAge(dr.getAge());
	    donor.setAvailable(dr.getAvailable());
	    donor.setBloodGroup(dr.getBloodGroup());
	    donor.setCity(dr.getCity());
	    donor.setEmail(dr.getEmail());
	    donor.setFullName(dr.getFullName());
	    donor.setGender(dr.getGender());
	    donor.setPhone(dr.getPhone());
	    Donor newdonor=donorRepo.save(donor);
	    return new DonorResponse(newdonor); 
	}
	
	public void deleteDonorById(Integer id) {
		Optional<Donor> don=donorRepo.findById(id);
		if(don.isEmpty()) {
			throw new DonorNotFoundException("Donor not Found With Id : "+id );
		}
		donorRepo.deleteById(id);
	}

	public List<DonorResponse> getDonorBloodeGroup(String blood) {
        List<Donor> list=donorRepo.findByBloodGroup(blood);
        List<DonorResponse> listRes=new ArrayList<>();
        if(list.isEmpty()) {
        	throw new DonorNotFoundException(blood.toUpperCase()+" blood Group not Avalebal");
        }
        for(Donor donor : list) {
        	listRes.add(new DonorResponse(donor));
        }
		return listRes;
	 }
	 public List<DonorResponse> getDonorByCity(String city){
		List<Donor> list=donorRepo.findByCity(city);
		List<DonorResponse> listRes=new ArrayList<>();
	    if(list.isEmpty()) {
	       	throw new DonorNotFoundException("blood Group not Avalebal in "+city.toUpperCase());
	    }
	    for(Donor donor : list) {
	    	listRes.add(new DonorResponse(donor));
	    }
		return listRes;
	}
	public List<DonorResponse> getDonorByCityAndBlood(String city,String blood){
		List<Donor> list=donorRepo.findByCityAndBloodGroup(city,blood);
		List<DonorResponse> listRes=new ArrayList<>();
	    if(list.isEmpty()) {
	       	throw new DonorNotFoundException(blood+" blood Group not Avalebal in "+city.toUpperCase());
	    }
	    for(Donor donor : list) {
	    	listRes.add(new DonorResponse(donor));
	    }
		return listRes;
	}
}
