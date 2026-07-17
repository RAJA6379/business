package edu.jsp.Payment_Details.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.Payment_Details.Entity.UserEntity;
import edu.jsp.Payment_Details.Service.UserService;

@RestController
@RequestMapping("/UserController")
public class UserController {
   
	@Autowired
	UserService services;
	
	@PostMapping("/save")
	public UserEntity save (@RequestBody UserEntity user) {
		return services.save(user); 
	}
	@GetMapping("/disable/{id}")
	public UserEntity disable(@PathVariable int id) {
		return services.disable(id);
	}
	@GetMapping("/getall")
	public List <UserEntity> getallUserEntity(){
		return services.getallUserEntity();
	}
	@DeleteMapping("/delete/{id}")
	public UserEntity delete (@PathVariable int id) {
		return services.delete(id);
		
	}
}
