/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.company.make_my_trip.Repository;

import com.company.make_my_trip.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Elangovan
 */
public interface UserRepository extends JpaRepository<User, Integer>{
    
}
