/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.RequestDto;

import com.company.make_my_trip.Enums.City;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author Elangovan
 */
@Data
public class SearchFlightDto {
    private City fromCity;
    private City toCoty;
    private LocalDate journeyDate;
    
}
