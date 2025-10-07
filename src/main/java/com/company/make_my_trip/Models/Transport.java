/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Models;

import com.company.make_my_trip.Enums.ModeOfTransport;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Elangovan
 */
@Entity
@Table(name="transport")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Transport {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer transportId;
    
    @Enumerated(value = EnumType.STRING)
    private ModeOfTransport modeOfTransport;
    
    private LocalDate journeyDate;
    
    private LocalTime startTime;
    
    private double journeyTime;
    
    private String companyName;
    
    
    @ManyToOne
    @JoinColumn
    private Routes route;
    
    @OneToMany(mappedBy = "transport",cascade = CascadeType.ALL)
    List<Seat> seatList=new ArrayList<>();
    
    @OneToMany(mappedBy = "transport",cascade = CascadeType.ALL)
    List<Booking> bookings=new ArrayList<>();
    
    
}
