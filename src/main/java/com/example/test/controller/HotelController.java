package com.example.test.controller;

import com.example.test.entity.Hotel;
import com.example.test.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view/hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    // CRUD
    @GetMapping
    public List<Hotel> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @GetMapping("/{id}")
    public Hotel getHotel(@PathVariable Long id) {
        return hotelService.getHotel(id);
    }

    @PostMapping
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return hotelService.createHotel(hotel);
    }

    @PostMapping("/{id}/amenities")
    public Hotel addAmenities(@PathVariable Long id, @RequestBody List<String> newAmenities) {
        return hotelService.addAmenities(id, newAmenities);
    }

    // Search endpoints
    @GetMapping("/search/name")
    public List<Hotel> searchByName(@RequestParam String name) {
        return hotelService.searchByName(name);
    }

    @GetMapping("/search/brand")
    public List<Hotel> searchByBrand(@RequestParam String brand) {
        return hotelService.searchByBrand(brand);
    }

    @GetMapping("/search/city")
    public List<Hotel> searchByCity(@RequestParam String city) {
        return hotelService.searchByCity(city);
    }

    @GetMapping("/search/country")
    public List<Hotel> searchByCountry(@RequestParam String country) {
        return hotelService.searchByCountry(country);
    }

    @GetMapping("/search/amenity")
    public List<Hotel> searchByAmenity(@RequestParam String amenity) {
        return hotelService.searchByAmenity(amenity);
    }

    @GetMapping("/search/name-brand")
    public List<Hotel> searchByNameAndBrand(@RequestParam String name,
                                            @RequestParam String brand) {
        return hotelService.searchByNameAndBrand(name, brand);
    }

    // Histogram
    @GetMapping("/histogram")
    public Map<String, Long> histogram(@RequestParam String type) {
        return hotelService.histogram(type);
    }
}
