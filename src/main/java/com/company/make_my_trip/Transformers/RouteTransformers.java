/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Transformers;

import com.company.make_my_trip.Models.Routes;
import com.company.make_my_trip.RequestDto.AddRouteDto;

/**
 *
 * @author Elangovan
 */
public class RouteTransformers {
    public static Routes convertDtoToEntity(AddRouteDto addRouteDto)
    {
        Routes routeObject=Routes.builder().
                           fromCity(addRouteDto.getFromCity()).
                           toCity(addRouteDto.getToCity()).
                           listOfStopBetween(addRouteDto.getStopsInBetween()).
                           modeOfTransport(addRouteDto.getModeOfTransport()).build();
        return routeObject;
                               
        
    }
    
}
