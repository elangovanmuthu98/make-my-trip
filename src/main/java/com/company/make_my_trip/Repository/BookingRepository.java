/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.company.make_my_trip.Repository;

import com.company.make_my_trip.Models.Booking;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author Elangovan
 */
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    @Query(nativeQuery = true,value = "SELECT * FROM bookings WHERE journey_date LIKE %:journeyDateInput% AND transport_transport_id LIKE %:transportIdInput%")
    List<Booking> findBookings(LocalDate journeyDateInput, Integer transportIdInput);

    
    
}
