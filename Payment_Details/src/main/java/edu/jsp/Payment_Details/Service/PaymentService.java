package edu.jsp.Payment_Details.Service;



import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jsp.Payment_Details.Doa.PaymentDoa;
import edu.jsp.Payment_Details.Entity.PaymentEntity;

@Service
public class PaymentService {
	@Autowired
    PaymentDoa doa;  
	
	public PaymentEntity save(PaymentEntity user) {
		try {
		user.setUpdateat(LocalDateTime.now());
		user.setTransactiontype(1);
		}catch (Exception e) { 
			// TODO: handle exception
			System.out.println("user already exits");
		}
		return doa.save(user);
	}

	public List<PaymentEntity> getallPaymentEntity() {
		// TODO Auto-generated method stub
		return doa.findAll();
	}

	public PaymentEntity disable(int id) {
	    PaymentEntity PaymentEntity = doa.findById(id).get();
	   
	    try {
	    	PaymentEntity.setActiveflag(0);
	    PaymentEntity.setUpdateat(LocalDateTime.now());
	    PaymentEntity.setTransactiontype(2);}
	    catch (Exception e) {
			// TODO: handle exception
	    	System.out.println("data is not disable");
		}
		return doa.save(PaymentEntity); 
	}

	public PaymentEntity delete(int id) {
	  PaymentEntity PaymentEntity = doa.findById(id).get();
	 try {
	  PaymentEntity.setActiveflag(2);
	  PaymentEntity.setUpdateat(LocalDateTime.now());
	  PaymentEntity.setTransactiontype(0);
	 } catch (Exception e) {
			// TODO: handle exception
		 System.out.println("data is not deleted");
		} 
		return doa.save(PaymentEntity);
	}

	public List<PaymentEntity> getall() {
		// TODO Auto-generated method stub
		return doa.findAll();
	}
}
