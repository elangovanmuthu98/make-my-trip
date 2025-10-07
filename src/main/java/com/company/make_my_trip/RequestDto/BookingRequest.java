/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.RequestDto;

import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author Elangovan
 */
@Data
public class BookingRequest {
    private String seatNos; //Comma seperated Values : 1A,1C,1E

    private LocalDate journeyDate;

    private Integer transportId;

    private Integer userId;
    
}
