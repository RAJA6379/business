package edu.jsp.Payment_Details.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.Payment_Details.Entity.PaymentEntity;

public interface repository extends JpaRepository<PaymentEntity, Integer> {

	

}
