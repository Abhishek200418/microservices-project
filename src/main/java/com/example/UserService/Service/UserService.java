package com.example.UserService.Service;

import com.example.UserService.Configuration.SpringConfiguration;
import com.example.UserService.JWT.JwtUtil;
import com.example.UserService.Model.User;
import com.example.UserService.Repository.UserRepo;
import com.example.UserService.dto.Coursedto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private WebClient webClient;


    public User register(User user){
        String password= passwordEncoder.encode(user.getPassword());
        user.setPassword(password);
        return repo.save(user);
    }

    public String login(User user){
        User dbuser= repo.findByUsername(user.getUsername());
        if(dbuser!=null && passwordEncoder.matches(user.getPassword(), dbuser.getPassword())){
            return jwtUtil.generateToken(user.getUsername());
        }
        return "Invalid Credentials";
    }

    public List<User> getAllUsers(){
        return repo.findAll();
    }
    public User getuserbtid(int id){
        return repo.findById(id).orElse(null);
    }

    public User updateUser(User user){
        return repo.save(user);
    }
    public void Delete(int id){
        repo.deleteById(id);
    }

    public List<Coursedto> getcoursebyuserid(int user_id){
        return webClient.get()
                .uri("http://localhost:8080/courses/user/" + user_id)
                .retrieve()
                .bodyToFlux(Coursedto.class)
                .collectList()
                .block();
    }


    }




