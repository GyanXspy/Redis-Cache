package in.redis.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import in.redis.main.entity.user;
import in.redis.main.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repository;

	@CachePut(value = "users", key = "#user.id")
	public user saveUser(user user) {
		return repository.save(user);
	}
	
	@Cacheable(value = "users", key = "#id")
	public user getUserById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	@CacheEvict(value = "users", key = "#id")
	public void DeleteUserById(Long id) {
		repository.deleteById(id);
	}
}
