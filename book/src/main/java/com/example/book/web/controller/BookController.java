package com.example.book.web.controller;

import java.util.Optional;

import com.example.book.Reporsitory.BookRpository;
import com.example.book.exeptions.NoSuchElementFoundException;
import com.example.book.model.Book;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Tag(name="Book", description="the Book API")
@RestController
public class BookController {

    @Autowired
    private BookRpository rb;
    @Operation(summary= "Fetch all bookss", description="Fetch all books entries and their data")
    @GetMapping("/Books")
    public List<Book> ListeBooks() {
        return rb.findAll();
    }


    @Operation(summary= "Fetch book by id", description="Fetch book by id entries and their data")
    @GetMapping("/Books/{id}")
    public Book afficherUnBook(@PathVariable int id) {
        return rb.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementFoundException("Le book avec id " + id + " n'existe pas")
                );
    }
    @Operation(summary= "delet book by id", description="delet book  by id")
    @DeleteMapping("/Books/delet/{id}")
    public void suprimeBook(@PathVariable int id){

        rb.deleteById(id);
    }
    @Operation(summary= "add book ", description="add book")
    @PostMapping("/Books/add")
    public void addBook(@RequestBody Book b){
        rb.save(b);
    }




    @Operation(summary= "update book by id", description="update book by id")
    @PutMapping("/Books/update/{id}")
    public void updateBook(@PathVariable int id,
                            @RequestParam(required = false) String titel,
                            @RequestParam(required = false) String  isbn,
                              @RequestParam(required = false) String  author) {
        Optional<Book> ob= rb.findById(id);
        if ( ob.isPresent() ){
            Book b= ob.get();


        if (titel != null && !titel.isEmpty()) {
            b.setTitle(titel);
        }
        if (author != null && !author.isEmpty()) {
            b.setAuthor(author);
        }
        if (isbn != null && !isbn.isEmpty()) {
            b.setIsbn(isbn);
        }

        // save changes
        rb.save(b);}
    }
    @Operation(summary= "change the availability of book", description="change the availability of book")

    @PutMapping("/books/{id}/availability")
    public void updateAvailability(
            @PathVariable int id,
            @RequestParam boolean available
    ) {
        Book book = rb.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setAvailable(available);
        rb.save(book);
    }



}