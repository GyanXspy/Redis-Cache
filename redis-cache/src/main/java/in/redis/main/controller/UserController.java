package in.redis.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.redis.main.entity.user;
import in.redis.main.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("{id}")
	public ResponseEntity<user> getUserById(@PathVariable Long id){
		user user = userService.getUserById(id);
		return ResponseEntity.ok(user);
	}
	@PostMapping
	public ResponseEntity<user> createUser(@RequestBody user user){
		user user2= userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user2);
	}
}
