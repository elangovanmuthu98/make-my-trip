/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Models;

import com.company.make_my_trip.Enums.City;
import com.company.make_my_trip.Enums.ModeOfTransport;
import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author Elangovan
 */
@Entity
@Table(name="routes")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Routes {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer routeId;
    
    @Enumerated(value = EnumType.STRING)
    private City fromCity;
    
    @Enumerated(value=EnumType.STRING)
    private City toCity;
    
    private String listOfStopBetween;
    
    @Enumerated(value = EnumType.STRING)
    private ModeOfTransport modeOfTransport;
    
    @OneToMany(mappedBy = "route",cascade = CascadeType.ALL)
    private List<Transport> transportList=new ArrayList<>();
    
}
