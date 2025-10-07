/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Service;

import ch.qos.logback.core.testUtil.MockInitialContext;
import com.company.make_my_trip.Enums.City;
import com.company.make_my_trip.Enums.ModeOfTransport;
import com.company.make_my_trip.Exception.RouteNotFoundException;
import com.company.make_my_trip.Models.Routes;
import com.company.make_my_trip.Models.Transport;
import com.company.make_my_trip.Repository.RouteRepository;
import com.company.make_my_trip.Repository.TransportRepository;
import com.company.make_my_trip.RequestDto.AddTransportDto;
import com.company.make_my_trip.RequestDto.SearchFlightDto;
import com.company.make_my_trip.ResponseDto.FlightResult;
import com.company.make_my_trip.Transformers.TransportTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Elangovan
 */
@Service
public class TransportService {
    
    @Autowired
    private TransportRepository transportRepository;
    
    @Autowired
    private RouteRepository routeRepository;
    
    public String addTransport(AddTransportDto addTransportDto) throws Exception
    {
        Transport transportObj=TransportTransformer.convertDtoToEntity(addTransportDto);
        Optional<Routes> optionalRoutes=routeRepository.findById(addTransportDto.getRouteId());
        
        if(!optionalRoutes.isPresent())
        {
            throw new RouteNotFoundException("Route Id is incorrect");
            
        }
        
        Routes route= optionalRoutes.get();
        
        transportObj.setRoute(route);
        
        route.getTransportList().add(transportObj);
        
        routeRepository.save(route);
        
        return "Transport has been added successfully";
                
        
        
    }
    public List<FlightResult> searchForFlights(SearchFlightDto searchFlightDto)
    {
        List<Routes> routes=routeRepository.findRoutesByFromCityAndToCityAndModeOfTransport(searchFlightDto.getFromCity(), searchFlightDto.getToCoty(), ModeOfTransport.FLIGHT);
        
        List<FlightResult> flightResults=new ArrayList<>();
        
        for(Routes route: routes)
        {
            List<Transport> transportList=route.getTransportList();
            
            for(Transport transport:transportList)
            {
                if(transport.getJourneyDate().equals(searchFlightDto.getJourneyDate()))
                {
                    FlightResult result=TransportTransformer.convertEntityToFlightResult(transport);
                    result.setListOfStopInBetween(route.getListOfStopBetween());
                    flightResults.add(result);
                }
            }
        }
        return flightResults;
    }
    
    
}
