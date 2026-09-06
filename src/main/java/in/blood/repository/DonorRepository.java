package in.blood.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.blood.entity.Donor;

public interface DonorRepository extends JpaRepository<Donor,Integer> {

	public List<Donor> findByBloodGroup(String blood); 
	public List<Donor> findByCity(String city);
	public List<Donor> findByCityAndBloodGroup(String city,String blood);
}
