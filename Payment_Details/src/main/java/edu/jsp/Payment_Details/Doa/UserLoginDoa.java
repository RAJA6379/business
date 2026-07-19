package edu.jsp.Payment_Details.Doa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import edu.jsp.Payment_Details.Entity.UserLoginEntity;
import edu.jsp.Payment_Details.Repository.UserLoginRepository;

@Repository
public class UserLoginDoa {

	@Autowired
	UserLoginRepository repository;
	
	public UserLoginEntity save(UserLoginEntity user) {
		// TODO Auto-generated method stub
		return repository.save(user);
	}

	public List<UserLoginEntity> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}
	
	
}
