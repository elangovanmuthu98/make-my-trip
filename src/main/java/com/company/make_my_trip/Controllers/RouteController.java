/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.make_my_trip.Controllers;

import com.company.make_my_trip.RequestDto.AddRouteDto;
import com.company.make_my_trip.Service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Elangovan
 */
@RestController
@RequestMapping("/route")
public class RouteController {
    
    @Autowired
    private RouteService routeService;
    
    
    @PostMapping("/add")
    public String addRoute(@RequestBody AddRouteDto addRouteDto)
    {
        return routeService.addRoutes(addRouteDto);
    }
    
}
