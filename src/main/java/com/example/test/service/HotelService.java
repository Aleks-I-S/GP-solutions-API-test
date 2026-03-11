package com.example.test.service;

import com.example.test.entity.Hotel;
import com.example.test.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotel(Long hotelId) {
        return hotelRepository.findById(hotelId)
                .orElseThrow(() -> new NoSuchElementException("Hotel not found: " + hotelId));
    }

    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel addAmenities(Long hotelId, List<String> newAmenities) {
        Hotel existingHotel = getHotel(hotelId);
        existingHotel.getAmenities().addAll(newAmenities);
        return hotelRepository.save(existingHotel);
    }

    public List<Hotel> searchByName(String name) {
        return hotelRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Hotel> searchByBrand(String brand) {
        return hotelRepository.findByBrandContainingIgnoreCase(brand);
    }

    public List<Hotel> searchByCity(String city) {
        return hotelRepository.findByAddress_CityContainingIgnoreCase(city);
    }

    public List<Hotel> searchByCountry(String country) {
        return hotelRepository.findByAddress_CountryContainingIgnoreCase(country);
    }

    public List<Hotel> searchByAmenity(String amenity) {
        return hotelRepository.findByAmenitiesContainingIgnoreCase(amenity);
    }

    public List<Hotel> searchByNameAndBrand(String name, String brand) {
        return hotelRepository.findByNameContainingIgnoreCaseAndBrandContainingIgnoreCase(name, brand);
    }

    // Histogram
    public Map<String, Long> histogram(String type) {

        String key = type.toLowerCase();

        switch (key) {
            case "brand":
                return convertToMap(hotelRepository.countByBrand());
            case "city":
                return convertToMap(hotelRepository.countByCity());
            case "country":
                return convertToMap(hotelRepository.countByCountry());
            case "amenities":
                return convertToMap(hotelRepository.countByAmenity());
            default:
                throw new IllegalArgumentException("Invalid histogram type: " + type);
        }
    }

    private Map<String, Long> convertToMap(List<Object[]> rows) {
        Map<String, Long> result = new HashMap<>();
        for (Object[] row : rows) {
            result.put(row[0].toString(), (Long) row[1]);
        }
        return result;
    }
}
