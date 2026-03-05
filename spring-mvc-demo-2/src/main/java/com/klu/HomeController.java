package com.klu;

import java.util.ArrayList;
import java.util.Iterator;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class HomeController {
	ArrayList<User> users = new ArrayList<>();
	
	@GetMapping
	public ArrayList<User> getUser()
	{
		return users;
	}
	
	@PostMapping
	@ResponseBody
	public User addUSer(@RequestBody User user)
	{
		users.add(user);
		return user;
	}
	@GetMapping("/{id}")
	public User getUserById(@PathVariable int id)
	{
		for(User u:users)
		{
			if(u.getId() == id)
			{
				return u;
			}
		}
		return null;
	}
	@PutMapping("/{id}")
	public String upadateUserData(@PathVariable int id,@RequestBody User updated)
	{
		for(User u: users)
		{
			if(u.getId() == id)
			{
				u.setName(updated.getName());
				return "UPDATED SUCCESSFULLY";
			}
		}
		return "USER NOT FOUND";
	}
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable int id)
	{
		Iterator<User> it = users.iterator();
		while(it.hasNext())
		{
			User u = it.next();
			if(u.getId() == id)
			{
				it.remove();
				return "DELETE DATA SUCCESSFULLY";
			}
		}
		return "USER NOT FOUND";
	}
}
