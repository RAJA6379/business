package edu.jsp.Payment_Details.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.Payment_Details.Entity.UserLoginEntity;

public interface  UserLoginRepository extends JpaRepository<UserLoginEntity, String>{

	Optional<UserLoginEntity> findById(int id);

	//UserLoginEntity save(UserLoginEntity user);

}
