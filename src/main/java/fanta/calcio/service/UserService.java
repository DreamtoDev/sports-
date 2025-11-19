package fanta.calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fanta.calcio.repository.UserRepository;
import fanta.calcio.entity.User;

@Service
public class UserService {
	
	@Autowired
    UserRepository userRepository;
	
	public Optional<User> getById(Long id) {
		return userRepository.findById(id);
	}
	
	public User findByUsername(String username) {
	    return userRepository.findByUsername(username).get();
	}

	// READ
	public List<User> getEmployees() {
	    return userRepository.findAll();
	}

	public User save(User u) {
		return userRepository.save(u);
	}
	
}