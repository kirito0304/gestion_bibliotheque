package com.example.Bookingbook.Reporsitory;

import com.example.Bookingbook.model.BookingBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingBookRpository extends JpaRepository<BookingBook, Integer> {





}

