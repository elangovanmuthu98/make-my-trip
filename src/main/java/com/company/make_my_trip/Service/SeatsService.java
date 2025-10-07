/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Service;

import com.company.make_my_trip.Enums.SeatType;
import com.company.make_my_trip.Models.Seat;
import com.company.make_my_trip.Models.Transport;
import com.company.make_my_trip.Repository.SeatRepository;
import com.company.make_my_trip.Repository.TransportRepository;
import com.company.make_my_trip.RequestDto.AddFlightSeatDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Elangovan
 */
@Service
public class SeatsService {
    
    @Autowired
    private TransportRepository transportRepository;
    
    @Autowired
    private SeatRepository seatRepository;
    
    public String addFlightSeats(AddFlightSeatDto seatDto)
    {
        Transport transport= transportRepository.findById(seatDto.getTransportId()).get();
        
        for(int i=1;i<=seatDto.getNoOfEconomySeats();i++)
        {
            Seat seat=Seat.builder().seatNo("E"+i)
                    .seatType(SeatType.ECONOMY).
                    price(seatDto.getPriceOfEconomySeat()).
                    transport(transport).build();
            
            transport.getSeatList().add(seat);
            
        }
        for(int i=1;i<=seatDto.getNoOfEconomySeats();i++)
        {
            Seat seat=Seat.builder().seatNo(String.valueOf("B"+i))
                    .seatType(SeatType.BUSINESS).
                    price(seatDto.getPriceOfBusinessSeat()).
                    transport(transport).build();
            
            transport.getSeatList().add(seat);
            
        }
        transportRepository.save(transport);
        
        return "defined seats have been added";
    }
    
}
