package com.travelbooking.controller;
import java.time.LocalDate;

import com.travelbooking.model.Booking;
import com.travelbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000") // Allow React frontend to access
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
    	System.out.println("Received: " + booking.getDestination() + ", " + booking.getTravelDate() + ", " + booking.getPaymentMode());
        return bookingService.saveBooking(booking);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
    }
    @GetMapping("/test")
    public String testInsert() {
        Booking b = new Booking("TestCity", LocalDate.of(2025, 11, 1), "Card");
        bookingService.saveBooking(b);
        return "Inserted";
    }

}
