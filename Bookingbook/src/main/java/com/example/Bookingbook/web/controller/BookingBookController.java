package com.example.Bookingbook.web.controller;

import java.time.LocalDate;
import java.util.Optional;

import com.example.Bookingbook.DTO.book.BookDTO;
import com.example.Bookingbook.DTO.book.BookingBookBook;
import com.example.Bookingbook.DTO.client.BookingBookClient;
import com.example.Bookingbook.DTO.client.ClientDTO;
import com.example.Bookingbook.Reporsitory.BookingBookRpository;
import com.example.Bookingbook.exeptions.NoSuchElementFoundException;
import com.example.Bookingbook.model.BookingBook;
import com.example.Bookingbook.model.BookingBookResponse;
import com.example.Bookingbook.model.BookingBookStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import java.util.List;

@Tag(name="BookingBook", description="the BookingBook API")
@RestController
public class BookingBookController {

    @Autowired
    private BookingBookRpository rb;
    @Autowired
    private BookingBookBook bbb ;
    @Autowired
    private BookingBookClient bbc;
    @Operation(summary= "Fetch all BookingBook", description="Fetch all BookingBook entries and their data")
    @GetMapping("/BookingBooks")
    public List<BookingBook> ListeBookingBooks() {
        return rb.findAll();
    }


    @Operation(summary= "Fetch BookingBook by id", description="Fetch BookingBook by id entries and their data")
    @GetMapping("/BookingBooks/{id}")
    public BookingBookResponse afficherUnBookingBook(@PathVariable int id) {
        BookingBook b = rb.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementFoundException("Le BookingBook avec id " + id + " n'existe pas")
                );
        BookDTO bd=bbb.afficherById(b.getBookId());
        ClientDTO cd=bbc.afficherById(b.getClientId());
        return new BookingBookResponse(b.getId(),bd,cd,b.getBorrowDate(),b.getReturnDate(),b.getStatus());

    }
    @Operation(summary= "delet BookingBook by id", description="delet BookingBook  by id")
    @DeleteMapping("/BookingBooks/delet/{id}")
    public void suprimeBookingBook(@PathVariable int id){
        BookingBook booking = rb.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        rb.deleteById(id);
        bbb.updateAvailability(booking.getBookId(), true);;
    }
    @Operation(summary= "add BookingBook ", description="add BookingBook")
    @PostMapping("/BookingBooks/add")
    public void addBook(@RequestBody BookingBook b){
        BookDTO bd=bbb.afficherById(b.getBookId());
        ClientDTO cd=bbc.afficherById(b.getClientId());
        if(bd==null||cd==null){throw new RuntimeException("erreur");}
        // 1️⃣ Save booking
        b.setStatus(BookingBookStatus.BORROWED);
        BookingBook savedBooking = rb.save(b);

        // 2️⃣ Set book as unavailable
        bbb.updateAvailability(b.getBookId(), false);
    }




    @Operation(summary= "update BookingBook by id", description="update BookingBook by id")
    @PutMapping("/BookingBooks/update/{id}")
    public void updateBook(@PathVariable int id,
                            @RequestParam(required = false) Integer bookId,
                            @RequestParam(required = false) Integer clientId,
                              @RequestParam(required = false) LocalDate borrowDate,
                           @RequestParam(required = false) LocalDate returnDate) {
        Optional<BookingBook> ob= rb.findById(id);
        if ( ob.isPresent() ){
            BookingBook b= ob.get();


            if (bookId != null) {
                b.setBookId(bookId);
            }

            if (clientId != null) {
                b.setClientId(clientId);
            }

            if (borrowDate != null) {
                b.setBorrowDate(borrowDate);
            }

            if (returnDate != null) {
                b.setReturnDate(returnDate);
            }

             rb.save(b);

        }
    }
    @Operation(summary= "set return date and change the availeble of book ", description="set return date and change the availeble of book")
    @PutMapping("/bookings/{id}/return")
    public BookingBook returnBook(@PathVariable int id) {

        BookingBook booking = rb.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingBookStatus.RETURNED);
        booking.setReturnDate(LocalDate.now());

        // Make book available again
        bbb.updateAvailability(booking.getBookId(), true);

        return rb.save(booking);
    }



}