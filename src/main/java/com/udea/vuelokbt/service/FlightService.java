package com.udea.vuelokbt.service;

import com.udea.vuelokbt.dao.IFlightDAO;
import com.udea.vuelokbt.exception.FlightNotFoundException;
import com.udea.vuelokbt.model.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightService {
    @Autowired private IFlightDAO DAO;

    public Flight save(Flight flight) {
        return DAO.save(flight);
    }

    public String delete(Long id) {
        DAO.deleteById(id);
        return "Flight deleted";
    }

    public Iterable<Flight> list() {
        return DAO.findAll();
    }

    public Optional<Flight> listId(Long id) {
        return DAO.findById(id);
    }

    public Flight update(Flight flight) {
        Flight existingFlight = DAO.findById(flight.getIdFlight()).orElse(null);
        existingFlight.setNombreAvion(flight.getNombreAvion());
        existingFlight.setNumeroVuelo(flight.getNumeroVuelo());
        existingFlight.setOrigen(flight.getOrigen());
        existingFlight.setDestino(flight.getDestino());
        existingFlight.setRating(flight.getRating());
        existingFlight.setPlanVuelo(flight.getPlanVuelo());
        existingFlight.setCapacidad(flight.getCapacidad());
        existingFlight.setCumplido(flight.getCumplido());

        return DAO.save(flight);
    }

    public List<Flight> viewBestFlight() throws FlightNotFoundException {
        List<Flight> flights = DAO.viewBestFlight();
        if(flights.size()>0)
            return flights;
        else throw new FlightNotFoundException("No flight found ");
    }
}
