package com.re.session8_bai2.repository;

import com.re.session8_bai2.model.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);

    @Modifying
    @Query("UPDATE Flight f SET f.availableSeats = f.availableSeats - 1 WHERE f.id = :id AND f.availableSeats > 0")
    int decreaseSeat(@Param("id") Long flightId);

    @Modifying
    @Query("UPDATE Flight f SET f.availableSeats = f.availableSeats + 1 WHERE f.id = :id")
    void increaseSeat(@Param("id") Long flightId);
}