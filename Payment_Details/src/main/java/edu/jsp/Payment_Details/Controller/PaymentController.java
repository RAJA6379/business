package edu.jsp.Payment_Details.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.Payment_Details.Entity.PaymentEntity;
import edu.jsp.Payment_Details.Service.PaymentService;


@RestController
@Component
@RequestMapping("/payment")
public class PaymentController {
  
	@Autowired
	PaymentService server;
	
	
	@PostMapping("/save")
	public PaymentEntity save(@RequestBody PaymentEntity user) {
		return server. save(user);
	}
	@GetMapping("/disable/{id}")
	public PaymentEntity disable (@PathVariable(name="id") int id) {
		return server.disable(id);
	}
	@GetMapping("/getall")
	public List<PaymentEntity> getallPaymentEntity(){
		return server.getallPaymentEntity();
	}
	@DeleteMapping("delete/{id}")
	public PaymentEntity delete (@PathVariable (name = "id") int id) {
		return server.delete(id);
	}
}
