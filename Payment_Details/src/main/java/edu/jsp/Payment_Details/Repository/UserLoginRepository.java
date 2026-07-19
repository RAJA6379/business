package edu.jsp.Payment_Details.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.Payment_Details.Entity.UserLoginEntity;

public interface  UserLoginRepository extends JpaRepository<UserLoginEntity, String>{

	//UserLoginEntity save(UserLoginEntity user);

}
