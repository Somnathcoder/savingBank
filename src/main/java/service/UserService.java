package service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import model.User;
import repository.UserRepository;
import security.JwtUtil;

@Service
public class UserService {

	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private UserRepository repo;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	public User register(User user) {
	    user.setPassword(encoder.encode(user.getPassword()));
	    return repo.save(user);
	}

	public String login(String email, String password) {

	    if (email == null || password == null) {
	        throw new RuntimeException("Email or Password is empty");
	    }

	    User user = repo.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    if (encoder.matches(password, user.getPassword())) {
	        return jwtUtil.generateToken(email);
	    }

	    throw new RuntimeException("Invalid credentials");
	}
    
    
}