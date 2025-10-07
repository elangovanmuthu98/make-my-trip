/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Transformers;

import com.company.make_my_trip.Models.Transport;
import com.company.make_my_trip.RequestDto.AddTransportDto;
import com.company.make_my_trip.ResponseDto.FlightResult;

/**
 *
 * @author Elangovan
 */
public class TransportTransformer {
    
    public static Transport convertDtoToEntity(AddTransportDto addTransportDto)
    {
     Transport transportObj=Transport.builder().
                            modeOfTransport(addTransportDto.getModeOfTransport()).
                            journeyDate(addTransportDto.getJourneyDate())
                            .journeyTime(addTransportDto.getJourneyTime()).
                            startTime(addTransportDto.getStartTime()).
                            companyName(addTransportDto.getCompanyName())
                             .build();
     
     return transportObj;
    }
    
    public static FlightResult convertEntityToFlightResult(Transport transport)
    {
        return FlightResult.builder().journeyDate(transport.getJourneyDate()).journeyTime(transport.getJourneyTime())
                .startTime(transport.getStartTime()).companyName(transport.getCompanyName()).build();
    }
    
}
