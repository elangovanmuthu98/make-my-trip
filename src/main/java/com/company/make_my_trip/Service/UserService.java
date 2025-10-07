/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Service;

import com.company.make_my_trip.Models.User;
import com.company.make_my_trip.Repository.UserRepository;
import com.company.make_my_trip.RequestDto.AddUserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

/**
 *
 * @author Elangovan
 */
@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    
    @Autowired
    private JavaMailSender emailSender;
    
    public String addUser(AddUserDto addUserDto)
    {
        User user=User.builder().age(addUserDto.getAge())
                .name(addUserDto.getName())
                .emailId(addUserDto.getEmailId())
                .build();
           userRepository.save(user);
           
          
       SimpleMailMessage mailMessage = new SimpleMailMessage();

        String body = "Hi! "+user.getName()+"\n" +
                "Welcome to Make your Trip Website. Book your flights, buses and trains conviniently here";

        mailMessage.setSubject("Welcome to Make your Trip");
        mailMessage.setFrom("springacciojob@gmail.com");
        mailMessage.setTo(user.getEmailId());
        mailMessage.setText(body);

        emailSender.send(mailMessage);

           
            return "User has been saved successfully";
    }
    
}
