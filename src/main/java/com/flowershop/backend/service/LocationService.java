package com.flowershop.backend.service;

import com.flowershop.backend.entity.Location;
import com.flowershop.backend.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public Location saveLocation(Location location) { return locationRepository.save(location); }

    public List<Location> getAllLocations() { return locationRepository.findAll(); }

    public List<Location> getByCity(String city) { return locationRepository.findByCity(city); }

    public Location updateLocation(Long id, Location updated) {
        Location existing = locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location not found"));
        existing.setShopName(updated.getShopName());
        existing.setAddress(updated.getAddress());
        existing.setCity(updated.getCity());
        existing.setCountry(updated.getCountry());
        existing.setPhone(updated.getPhone());
        return locationRepository.save(existing);
    }

    public void deleteLocation(Long id) { locationRepository.deleteById(id); }
}
