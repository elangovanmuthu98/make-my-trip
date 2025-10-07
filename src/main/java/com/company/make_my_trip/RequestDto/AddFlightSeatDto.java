/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.RequestDto;

import lombok.Data;

/**
 *
 * @author Elangovan
 */
@Data
public class AddFlightSeatDto {
    private int noOfEconomySeats;
    private int noOfBusinessSeats;
    private int priceOfBusinessSeat;
    private int priceOfEconomySeat;
    private int transportId;
}
