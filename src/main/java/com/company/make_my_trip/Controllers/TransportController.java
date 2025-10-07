/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Controllers;

import com.company.make_my_trip.RequestDto.AddTransportDto;
import com.company.make_my_trip.RequestDto.SearchFlightDto;
import com.company.make_my_trip.ResponseDto.FlightResult;
import com.company.make_my_trip.Service.TransportService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Elangovan
 */
@RestController
@RequestMapping("/transport")
@Slf4j
public class TransportController {
    
    @Autowired
    private TransportService transportService;
    
    @PostMapping("/add")
    public ResponseEntity addTransPort(@RequestBody AddTransportDto addTransportDto)
    {
        try{
            String result=transportService.addTransport(addTransportDto);
            return new ResponseEntity(result,HttpStatus.OK);
            
            
        }
        catch(Exception e)
        {
            log.error("Add transport failed {}",e.getMessage());
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
            
        }
    }
    
    @GetMapping("/searchFlights")
    public ResponseEntity searchFlights(@RequestBody SearchFlightDto searchFlightDto)
    {
        List<FlightResult> flightResults=transportService.searchForFlights(searchFlightDto);
        
        return new ResponseEntity(flightResults,HttpStatus.OK);
    }
    
    
    
}
