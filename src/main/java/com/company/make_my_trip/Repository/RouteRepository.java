/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.company.make_my_trip.Repository;

import com.company.make_my_trip.Enums.City;
import com.company.make_my_trip.Enums.ModeOfTransport;
import com.company.make_my_trip.Models.Routes;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Elangovan
 */
@Repository
public interface RouteRepository extends JpaRepository<Routes, Integer> {
    
    List<Routes> findRoutesByFromCityAndToCityAndModeOfTransport(City fromCity,City toCity, ModeOfTransport modeOfTransport);
    
}
