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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import rs.ac.singidunum.pj.entity.UfcEvent;
import rs.ac.singidunum.pj.service.UfcEventService;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping(path = "/api/ufc-event")
public class UfcEventController {
    private final UfcEventService service;

    @GetMapping
    public List<UfcEvent> getEvents() {
        return service.getAll();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<UfcEvent> getEventById(@PathVariable Integer id) {
        return ResponseEntity.of(service.getById(id));
    }

    @PostMapping
    public UfcEvent createEvent(@RequestBody UfcEvent entity) {
        return service.create(entity);
    }

    @PutMapping(path = "/{id}")
    public UfcEvent updateEvent(@PathVariable Integer id, @RequestBody UfcEvent entity) {
        return service.update(id, entity);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteEventById(@PathVariable Integer id) {
        service.deleteById(id);
    }
}
