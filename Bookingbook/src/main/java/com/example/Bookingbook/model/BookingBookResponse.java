package com.example.Bookingbook.model;

import com.example.Bookingbook.DTO.book.BookDTO;
import com.example.Bookingbook.DTO.client.ClientDTO;

import java.time.LocalDate;

public class BookingBookResponse {

    private int id;
    private BookDTO book;
    private ClientDTO client;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private BookingBookStatus status;

    public BookingBookResponse() {
    }

    // ✅ All-args constructor
    public BookingBookResponse(
            int id,
            BookDTO book,
            ClientDTO client,
            LocalDate borrowDate,
            LocalDate returnDate,
            BookingBookStatus status
    ) {
        this.id = id;
        this.book = book;
        this.client = client;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BookDTO getBook() {
        return book;
    }

    public void setBook(BookDTO book) {
        this.book = book;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public BookingBookStatus getStatus() {
        return status;
    }

    public void setStatus(BookingBookStatus status) {
        this.status = status;
    }
}
