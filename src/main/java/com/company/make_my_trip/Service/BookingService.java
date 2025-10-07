/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Service;

import com.company.make_my_trip.Models.Booking;
import com.company.make_my_trip.Models.Routes;
import com.company.make_my_trip.Models.Seat;
import com.company.make_my_trip.Models.TicketEntity;
import com.company.make_my_trip.Models.Transport;
import com.company.make_my_trip.Models.User;
import com.company.make_my_trip.Repository.BookingRepository;
import com.company.make_my_trip.Repository.TransportRepository;
import com.company.make_my_trip.Repository.UserRepository;
import com.company.make_my_trip.RequestDto.BookingRequest;
import com.company.make_my_trip.RequestDto.GetAvailableSeatsDto;
import com.company.make_my_trip.ResponseDto.AvailableSeatResponseDto;
import com.company.make_my_trip.Transformers.BookingTransformers;
import java.util.ArrayList;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Elangovan
 */
@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TransportRepository transportRepository;

    @Autowired
    private UserRepository userRepository;
    
     public List<AvailableSeatResponseDto> getAvailableSeatsResponse(GetAvailableSeatsDto entryDto){
         
        List<Booking> doneBookings = bookingRepository.findBookings(entryDto.getJourneyDate(),entryDto.getTransportId());
        Set<String> bookedSeats = new TreeSet<>();
        for(Booking booking:doneBookings){
            String str = booking.getSeatNo(); //1E,2E,3B,4B
            String[] bookedSeatsInThatBooking = str.split(",");

            for(String seatNo : bookedSeatsInThatBooking){
                bookedSeats.add(seatNo);
            }
        }

        Transport transport = transportRepository.findById(entryDto.getTransportId()).get();
        List<Seat> seatList = transport.getSeatList();
        //Total seats - Booked Seats :
        List<AvailableSeatResponseDto> finalAvailableSeats = new ArrayList<>();
        for(Seat seat : seatList){

            if(bookedSeats.contains(seat.getSeatNo())){
               continue;
            }
            else{
                //We will be building that response object
                AvailableSeatResponseDto availableSeat  = AvailableSeatResponseDto.builder()
                                            .seatPrice(seat.getPrice())
                        .seatType(seat.getSeatType())
                        .seatNo(seat.getSeatNo())
                        .build();

                finalAvailableSeats.add(availableSeat);
            }
        }
        return finalAvailableSeats;
         
     }
     
     
     public String makeABooking(BookingRequest bookingRequest){

        User userObj = userRepository.findById(bookingRequest.getUserId()).get();
        Transport transportObj = transportRepository.findById(bookingRequest.getTransportId()).get();

        Booking booking = BookingTransformers.convertRequestToEntity(bookingRequest);

        TicketEntity ticketEntity = createTicketEntity(transportObj,bookingRequest);


        //Set the FK
        booking.setTransport(transportObj);
        booking.setUser(userObj);
        booking.setTicketEntity(ticketEntity);



        //Setting the bidirectional mappings
            //Setting for ticket
            ticketEntity.setBooking(booking);

            //Setting the booking obj in the transport
            transportObj.getBookings().add(booking);

            //Setting the booking obj in the userObject
            userObj.getBookingList().add(booking);


        //Save kaise kroge figure out krna ////
        
        bookingRepository.save(booking);

        return "The seats Booked";

    }

    private TicketEntity createTicketEntity(Transport transport,BookingRequest bookingRequest){

        Integer totalPricePaid = findTotalPricePaid(transport,bookingRequest.getSeatNos());
        String routeDetails = getRouteDetails(transport);

        TicketEntity ticketEntity = TicketEntity.builder().allSeatNo(bookingRequest.getSeatNos())
                .journeyDate(bookingRequest.getJourneyDate())
                .startTime(transport.getStartTime())
                .routeDetails(routeDetails)
                .totalCostPaid(totalPricePaid)
                .build();

        return ticketEntity;
    }

    private String getRouteDetails(Transport transport){

        //"DELHI TO BANGALORE"
        Routes routes = transport.getRoute();
        String result = routes.getFromCity() + " TO "+routes.getToCity();
        return result;

    }

    private Integer findTotalPricePaid(Transport transport,String seatNos){

        //TODO Function to find the total price for all
        //INTERESTING : PLEASE TRY THIS
        List<Seat> allSeats=transport.getSeatList();
        String[] strArr=seatNos.split(",");
        Set<String> set=new TreeSet<>();
        for(String st:strArr)
        {
            set.add(st);
        }
        int price=0;
        for(Seat seat:allSeats)
        {
            if(set.contains(seat.getSeatNo()))
            {
                price+=seat.getPrice();
            }
        }
        return price;
    }

    
}
