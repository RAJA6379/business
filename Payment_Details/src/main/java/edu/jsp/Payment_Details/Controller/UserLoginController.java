package edu.jsp.Payment_Details.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.Payment_Details.Dto.UpdatePassword;
import edu.jsp.Payment_Details.Entity.UserLoginEntity;
import edu.jsp.Payment_Details.Service.UserLoginService;

@RestController
@RequestMapping("/userlogin")
public class UserLoginController {

	@Autowired
	UserLoginService service;
	
	@PostMapping("/save")
	public UserLoginEntity save(@RequestBody UserLoginEntity user ) {
		return service.save(user);
	}
	
	@GetMapping("/getall")
	public List <UserLoginEntity> getall(){
		return service.getall();
	}
	@PatchMapping("/updatepassword/{id}")
	public UserLoginEntity updatepassword(@PathVariable int id,@RequestBody UpdatePassword update) {
		return service.updatepassword(id,update.getPassword());
		
	}
}
