package com.example.Task_Manager.controller;

import com.example.Task_Manager.TokenUtil;
import com.example.Task_Manager.model.user;
import com.example.Task_Manager.repository.TaskRepository;
import com.example.Task_Manager.repository.UserRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private TokenUtil tokenUtil;

    @Autowired
    private TaskRepository taskRepo;

    // REGISTER
    @PostMapping("/register")
    public String register(@RequestBody user user){
        repo.save(user);
        return "Registered!!";
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody user user) {

        System.out.println("INPUT USERNAME: " + user.getUsername());
        System.out.println("INPUT PASSWORD: " + user.getPassword());

        user dbUser = repo.findByUsername(user.getUsername());

        System.out.println("DB USER: " + dbUser);

        if (dbUser == null) {
            return "User not found";
        }

        if (!dbUser.getPassword().equals(user.getPassword())) {
            return "Invalid password";
        }

        return tokenUtil.generateToken(user.getUsername());
    }

    // DELETE USER
    @DeleteMapping("/{username}")
    public String deleteUser(@PathVariable String username) {

        user user = repo.findByUsername(username);

        if (user == null) {
            return "User not found";
        }

        repo.delete(user);
        return "User deleted successfully!";
    }
    /*@PuttingMapping
    public Object updateNote(
    		@PathVariable Long id,
    		@RequestBody ote updatednote,
    		@RequestHeader("Authorization") String token)
    {
    		String username = tokenUtil.validateToken(token);
    				
    		if(username==null)
    		{
    			return "Unauthorized";
    		}
    		Optional<note> optionalNote = repo.findById(id);
    		
    }
   */
}