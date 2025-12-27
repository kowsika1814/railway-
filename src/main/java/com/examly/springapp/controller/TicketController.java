package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ticketss")
public class TicketController {

    @PostMapping
    public ResponseEntity<Void>createTicket(@RequestBody(required=false) Object body){
        if(body==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
                return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<Void>getAllTickets(){
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }    

    @GetMapping("/{id}")
    public ResponseEntity<String>getTicketById(@PathVariable Long id)
    {
        return ResponseEntity.ok("ticket"+id);
    }
    
}
