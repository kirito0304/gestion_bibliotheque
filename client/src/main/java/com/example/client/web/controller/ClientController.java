package com.example.client.web.controller;

import java.util.Optional;


import com.example.client.Reporsitory.ClientRpository;
import com.example.client.exeptions.NoSuchElementFoundException;
import com.example.client.model.Client;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import java.util.List;

@Tag(name="Book", description="the Book API")
@RestController
public class ClientController {

    @Autowired
    private ClientRpository rc;
    @Operation(summary= "Fetch all clients", description="Fetch all clients entries and their data")
    @GetMapping("/Clients")
    public List<Client> ListeClient() {
        return rc.findAll();
    }


    @Operation(summary= "Fetch Client by id", description="Fetch Client by id entries and their data")
    @GetMapping("/Clients/{id}")
    public Client afficherUnClient(@PathVariable int id) {
        return rc.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementFoundException("Le client avec id " + id + " n'existe pas")
                );
    }
    @Operation(summary= "delet Client by id", description="delet client  by id")
    @DeleteMapping("/Clients/delet/{id}")
    public void suprimeClient(@PathVariable int id){

        rc.deleteById(id);
    }
    @Operation(summary= "add Client ", description="add Client")
    @PostMapping("/Clients/add")
    public void addClient(@RequestBody Client c){
        rc.save(c);
    }




    @Operation(summary= "update Client by id", description="update Client by id")
    @PutMapping("/Clients/update/{id}")
    public void updateClient(@PathVariable int id,
                            @RequestParam(required = false) String name,
                            @RequestParam(required = false) String  email) {
        Optional<Client> oc= rc.findById(id);
        if ( oc.isPresent() ){
            Client c= oc.get();


        if (name != null && !name.isEmpty()) {
            c.setName(name);
        }
        if (email != null && !email.isEmpty()) {
            c.setEmail(email);
        }

        // save changes
        rc.save(c);}
    }


}