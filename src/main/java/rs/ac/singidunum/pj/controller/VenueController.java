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
import rs.ac.singidunum.pj.entity.Venue;
import rs.ac.singidunum.pj.service.VenueService;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping(path = "/api/venue")
public class VenueController {
    private final VenueService service;

    @GetMapping
    public List<Venue> getVenues() {
        return service.getAll();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Venue> getVenueById(@PathVariable Integer id) {
        return ResponseEntity.of(service.getById(id));
    }

    @PostMapping
    public Venue createVenue(@RequestBody Venue entity) {
        return service.create(entity);
    }

    @PutMapping(path = "/{id}")
    public Venue updateVenue(@PathVariable Integer id, @RequestBody Venue entity) {
        return service.update(id, entity);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteVenueById(@PathVariable Integer id) {
        service.deleteById(id);
    }
}
