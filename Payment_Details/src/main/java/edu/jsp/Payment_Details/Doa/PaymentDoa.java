package edu.jsp.Payment_Details.Doa;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import edu.jsp.Payment_Details.Entity.PaymentEntity;
import edu.jsp.Payment_Details.Repository.PaymentRepository;


@Repository
public class PaymentDoa {
    @Autowired
	PaymentRepository repository;
	public PaymentEntity save(PaymentEntity user) {
		// TODO Auto-generated method stub
		return repository.save(user);
	}
	public List<PaymentEntity> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}
	public Optional<PaymentEntity> findById(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id);
	}

}
