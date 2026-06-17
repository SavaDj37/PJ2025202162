package rs.ac.singidunum.pj.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import rs.ac.singidunum.pj.entity.Ticket;
import rs.ac.singidunum.pj.service.TicketService;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping(path = "/api/ticket")
public class TicketController {
    
    private final TicketService service;

    @GetMapping
    public List<Ticket> getTickets() {
        return service.getAll();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Integer id) {
        return ResponseEntity.of(service.getById(id));
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket entity) {
        return service.create(entity);
    }

    @PutMapping(path = "/{id}/pay")
    public Ticket payTicket(@PathVariable Integer id) {
        return service.pay(id);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteTicketById(@PathVariable Integer id) {
        service.deleteById(id);
    }
}
