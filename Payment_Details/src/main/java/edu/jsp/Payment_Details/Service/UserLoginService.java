package edu.jsp.Payment_Details.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jsp.Payment_Details.Doa.UserLoginDoa;
import edu.jsp.Payment_Details.Entity.UserLoginEntity;

@Service
public class UserLoginService {

	@Autowired
	UserLoginDoa Doa;
	
	public UserLoginEntity save(UserLoginEntity user) {
		// TODO Auto-generated method stub
		return Doa.save(user);
	}

	public List<UserLoginEntity> getall() {
		// TODO Auto-generated method stub
		return Doa.findAll();
	}

	public UserLoginEntity updatepassword(int id, String newPassword) {
		// TODO Auto-generated method stub
		Optional<UserLoginEntity> userLoginEntity = Doa.updatepassword(id);
		
		
			if(userLoginEntity.isPresent()) {
			UserLoginEntity user = userLoginEntity.get();
			
			user.setpassword(newPassword); 
			
		return Doa.save(user);
			}throw new RuntimeException("user is not found");
}
}
