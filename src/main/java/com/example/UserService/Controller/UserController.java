package com.example.UserService.Controller;

import com.example.UserService.Model.User;
import com.example.UserService.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService service;

    @PostMapping("/Login")
    public String login(@RequestBody User user){
        return service.login(user);
    }

    @PostMapping("/Register")
    public User register( @RequestBody User user){
        return service.register(user);
    }
    @GetMapping("Userdetails")
    public List<User> getdetails(){
        return service.getAllUsers();
    }

    @PutMapping("update")

    public User update(@RequestBody User user){
        return service.updateUser(user);
    }

    @GetMapping("user/{id}")
    public User getUserbyid(@PathVariable int id){
        return service.getuserbtid(id);
    }

    @DeleteMapping("User/{id}")
    public void delete(@PathVariable int id){
        service.Delete(id);
    }

}
