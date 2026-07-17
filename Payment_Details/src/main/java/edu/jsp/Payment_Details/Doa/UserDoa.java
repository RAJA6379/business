package edu.jsp.Payment_Details.Doa;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import edu.jsp.Payment_Details.Entity.UserEntity;
import edu.jsp.Payment_Details.Repository.UserRepository;

@Repository
public class UserDoa {

	@Autowired
	UserRepository repository;
	public UserEntity save(UserEntity user) {
		// TODO Auto-generated method stub
		return repository.save(user);
	}
	public Optional<UserEntity> findById(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id);
	}
	public List<UserEntity> findall() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

}
