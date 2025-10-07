/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Service;

import com.company.make_my_trip.Models.Routes;
import com.company.make_my_trip.Repository.RouteRepository;
import com.company.make_my_trip.RequestDto.AddRouteDto;
import com.company.make_my_trip.Transformers.RouteTransformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Elangovan
 */
@Service
public class RouteService {
    
    @Autowired
    private RouteRepository routeRepository;
    
    public String addRoutes(AddRouteDto addRouteDto)
    {
        Routes routeObj=RouteTransformers.convertDtoToEntity(addRouteDto);
        
        routeRepository.save(routeObj);
        
        return "Routes has been successfully added to DB";
    }
    
    
    
}
