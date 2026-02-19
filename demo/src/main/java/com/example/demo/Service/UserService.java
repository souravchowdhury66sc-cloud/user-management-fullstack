package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.User;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
	  private final List<User> users = new ArrayList<>();
	    private final AtomicLong counter = new AtomicLong();

	    public List<User> getAllUsers() {
	        return users;
	    }

	    public User saveUser(User user) {
	        user.setId(counter.incrementAndGet());
	        users.add(user);
	        return user;
	    }

	    public void deleteUser(Long id) {
	        users.removeIf(u -> u.getId().equals(id));
	    }

	    public User updateUser(Long id, User user) {
	        for (User u : users) {
	            if (u.getId().equals(id)) {
	                u.setName(user.getName());
	                u.setEmail(user.getEmail());
	                u.setRole(user.getRole());
	                return u;
	            }
	        }
	        return null;
	    }
}
