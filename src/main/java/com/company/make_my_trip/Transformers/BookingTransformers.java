/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Transformers;

import com.company.make_my_trip.Models.Booking;
import com.company.make_my_trip.RequestDto.BookingRequest;

/**
 *
 * @author Elangovan
 */
public class BookingTransformers {
    
     public static Booking convertRequestToEntity(BookingRequest bookingRequest){

        Booking bookingObj = Booking.builder().journeyDate(bookingRequest.getJourneyDate())
                .seatNo(bookingRequest.getSeatNos())
                .transportId(bookingRequest.getTransportId())
                .build();

        return bookingObj;
    }
    
}
