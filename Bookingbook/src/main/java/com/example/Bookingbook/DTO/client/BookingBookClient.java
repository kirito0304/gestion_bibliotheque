package com.example.Bookingbook.DTO.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name="client")
public interface BookingBookClient {
    @GetMapping("/Clients/{id}")
    ClientDTO afficherById(@PathVariable int id);
}
