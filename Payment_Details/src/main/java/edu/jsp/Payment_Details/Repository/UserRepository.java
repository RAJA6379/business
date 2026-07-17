package edu.jsp.Payment_Details.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.Payment_Details.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer>{ 

	

}
