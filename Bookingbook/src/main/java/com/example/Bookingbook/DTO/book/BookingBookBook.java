package com.example.Bookingbook.DTO.book;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="book")

public interface BookingBookBook {
    @GetMapping("/Books/{id}")
    BookDTO afficherById(@PathVariable int id);

    @PutMapping("/books/{id}/availability")
    void updateAvailability(
            @PathVariable("id") int bookId,
            @RequestParam("available") boolean available
    );
}
