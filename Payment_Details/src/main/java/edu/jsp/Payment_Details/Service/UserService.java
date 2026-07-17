package edu.jsp.Payment_Details.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jsp.Payment_Details.Doa.UserDoa;
import edu.jsp.Payment_Details.Entity.UserEntity;

@Service
public class UserService {

	@Autowired
	UserDoa Doa;
	public UserEntity save(UserEntity user) {
		// TODO Auto-generated method stub
		try {
			user.setUpdateAt(LocalDateTime.now());
			user.setActiveFlag(1);
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println("Data is already insert");
		}
		return Doa.save(user);
	}
	public UserEntity disable(int id) {
		UserEntity UserEntity = Doa.findById(id).get();
		// TODO Auto-generated method stub
		try {
			UserEntity.setActiveFlag(0);
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println("data isalready disable");
		}
		return Doa.save(UserEntity);
	}
	public List<UserEntity> getallUserEntity() {
		// TODO Auto-generated method stub
		return Doa.findall();
	}
	public UserEntity delete(int id) {
		// TODO Auto-generated method stub
		UserEntity UserEntity =  Doa.findById(id).get();
		try {
			UserEntity.setActiveFlag(2);
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println("data is not deleted");
		}
		return Doa.save(UserEntity);
	}
    
	
}
