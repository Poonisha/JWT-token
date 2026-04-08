package com.klu;


	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.CrossOrigin;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RequestParam;
	import org.springframework.web.bind.annotation.RestController;

	@RestController
	@CrossOrigin
	public class AppController {
	  @Autowired
	    JWTManager jwt;

	    @GetMapping("/login")
	    public String login(@RequestParam String username) {
	        return jwt.generateToken(username);
	    }

	    @GetMapping("/validate")
	    public String validate(@RequestParam String token) {
	        return jwt.validateToken(token);
	    }
	}
