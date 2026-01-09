package com.example.book.Reporsitory;

import com.example.book.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRpository extends JpaRepository<Book, Integer> {





}

