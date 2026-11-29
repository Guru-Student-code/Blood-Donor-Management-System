package in.blood.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DonorRequest {

   @NotBlank(message= "Name is required")
   private String fullName;
   @NotNull(message="Age is required")
   @Min(value=18, message="Age must be at least 18")
   private Integer age;
  private String gender;
  @NotBlank(message="Plese Enter BloodGroup")
  private String bloodGroup;
  private String city;
  private Long phone;
  @NotBlank(message="Email is required")
  @Email(message="Please enter valid email")
  private String email;
  private Boolean available;
		
  public DonorRequest() {
			
  }
		
  public DonorRequest(String fullName,Integer age,String gender,String bloodGroup,String city,Long phone,String email,Boolean available) {
     this.fullName = fullName;
     this.age = age;
     this.gender = gender;
     this.bloodGroup = bloodGroup;
     this.city = city;
     this.phone = phone;
     this.email = email;
     this.available = available;
  }
    
	public String getFullName() {
		return fullName;
	}
    public void setFullName(String fullName) {
		this.fullName = fullName;
    }
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Long getPhone() {
		return phone;
	}
	public void setPhone(Long phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
    }
	public void setEmail(String email) {
		this.email = email;
	}
	public Boolean getAvailable() {
		return available;
	}
	public void setAvailable(Boolean available) {
		this.available = available;
	} 
	
}
