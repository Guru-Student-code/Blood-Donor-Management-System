package in.blood.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.blood.dto.DonorRequest;
import in.blood.dto.DonorResponse;
import in.blood.service.DonorService;

@Controller
public class HomeController {
	
	@Autowired
	private DonorService service;
	
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("donors",service.getAllDonor());
		return "index";
	}
	
	@PostMapping(value="/save-donor",consumes = "application/x-www-form-urlencoded")
	public String saveDonor(DonorRequest dRequest) {
		service.saveDonor(dRequest);
		return "redirect:/";
	}
	
	@PostMapping(value="/donor-delete/{id}")
	public String deleteDonor(@PathVariable Integer id) {
		service.deleteDonorById(id);
		return "redirect:/";
	}
	
	@GetMapping("/edit-donor/{id}")
	public String edit(@PathVariable Integer id,Model model) {
		DonorResponse donor=service.getDonorById(id);
		model.addAttribute("donor",donor);
		return "edit-donor";
	}
	
	@PostMapping("/update-donor/{id}")
	public String update(@PathVariable Integer id,@ModelAttribute DonorRequest donorReq) {
		service.updateDonor(id, donorReq);
   		return "redirect:/";
	}
	              
	@GetMapping("/search-donor")
	public String serchDonor(@RequestParam(required=false) String bloodGroup,@RequestParam(required=false) String city,Model model) {
		List<DonorResponse> donor;
		if(bloodGroup!=null && !bloodGroup.isEmpty()&& city!=null && !city.isEmpty()) {
			donor=service.getDonorByCityAndBlood(city, bloodGroup);
		}else if(bloodGroup!=null && !bloodGroup.isEmpty()) {
			donor=service.getDonorBloodeGroup(bloodGroup);
		}else if(city!=null && !city.isEmpty()) {
			donor=service.getDonorByCity(city);
		}else {
			donor=service.getAllDonor();
		}
		
		model.addAttribute("donors",donor);
		return "search-donor";
	}
	
	@GetMapping("/add-donor")
	public String addDonorPage() {
	    return "add-donor";
	}

	@GetMapping("/donors")
	public String donorList(Model model) {
	    model.addAttribute("donors", service.getAllDonor());
	    return "donors";
	}
	
}
