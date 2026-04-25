package controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import model.User;
import security.JwtUtil;
import service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

  
	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private UserService service;
	
	@PostMapping("/login")
	public String login(@RequestBody User user) {
	    return  service.login(user.getEmail(), user.getPassword());
	}
    
}

