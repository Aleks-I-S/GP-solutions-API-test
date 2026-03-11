package com.example.test.repository;

import com.example.test.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    //Spring Data search methods
    List<Hotel> findByNameContainingIgnoreCase(String name);
    List<Hotel> findByBrandContainingIgnoreCase(String brand);
    List<Hotel> findByAddress_CityContainingIgnoreCase(String city);
    List<Hotel> findByAddress_CountryContainingIgnoreCase(String country);
    List<Hotel> findByAmenitiesContainingIgnoreCase(String amenity);

    List<Hotel> findByNameContainingIgnoreCaseAndBrandContainingIgnoreCase(String name, String brand);

    // Histogram queries
    @Query("SELECT h.brand, COUNT(h) FROM Hotel h GROUP BY h.brand")
    List<Object[]> countByBrand();

    @Query("SELECT h.address.city, COUNT(h) FROM Hotel h GROUP BY h.address.city")
    List<Object[]> countByCity();

    @Query("SELECT h.address.country, COUNT(h) FROM Hotel h GROUP BY h.address.country")
    List<Object[]> countByCountry();

    @Query("SELECT amenity, COUNT(h) FROM Hotel h JOIN h.amenities amenity GROUP BY amenity")
    List<Object[]> countByAmenity();
}
