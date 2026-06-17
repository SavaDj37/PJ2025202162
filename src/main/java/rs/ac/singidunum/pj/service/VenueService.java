package rs.ac.singidunum.pj.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import rs.ac.singidunum.pj.entity.Ticket;
import rs.ac.singidunum.pj.entity.UfcEvent;
import rs.ac.singidunum.pj.entity.Venue;
import rs.ac.singidunum.pj.repo.TicketRepository;
import rs.ac.singidunum.pj.repo.UfcEventRepository;
import rs.ac.singidunum.pj.repo.VenueRepository;

@Service
@RequiredArgsConstructor
public class VenueService {
    private final VenueRepository repository;
    private final UfcEventRepository eventRepository;
    private final TicketRepository ticketRepository;

    public List<Venue> getAll() {
        return repository.findAllByDeletedAtIsNull();
    }

    public Optional<Venue> getById(Integer id) {
        return repository.findOneByVenueIdAndDeletedAtIsNull(id);
    }

    public Venue create(Venue entity) {
        Venue venue = new Venue();
        venue.setName(entity.getName());
        venue.setCity(entity.getCity());
        venue.setCountry(entity.getCountry());
        venue.setAddress(entity.getAddress());
        venue.setCapacity(entity.getCapacity());
        venue.setCreatedAt(LocalDateTime.now());
        return repository.save(venue);
    }

    public Venue update(Integer id, Venue entity) {
        Venue venue = getById(id).orElseThrow();
        venue.setName(entity.getName());
        venue.setCity(entity.getCity());
        venue.setCountry(entity.getCountry());
        venue.setAddress(entity.getAddress());
        venue.setCapacity(entity.getCapacity());
        venue.setUpdatedAt(LocalDateTime.now());
        return repository.save(venue);
    }

    public void deleteById(Integer id) {
        Venue venue = getById(id).orElseThrow();
        LocalDateTime now = LocalDateTime.now();

        for (UfcEvent event : eventRepository.findAllByVenueVenueIdAndDeletedAtIsNull(id)) {
            for (Ticket ticket : ticketRepository.findAllByEventEventIdAndDeletedAtIsNull(event.getEventId())) {
                ticket.setDeletedAt(now);
                ticketRepository.save(ticket);
            }

            event.setDeletedAt(now);
            eventRepository.save(event);
        }

        venue.setDeletedAt(now);
        repository.save(venue);
    }
}
