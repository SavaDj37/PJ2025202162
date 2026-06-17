package rs.ac.singidunum.pj.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import rs.ac.singidunum.pj.entity.Ticket;
import rs.ac.singidunum.pj.entity.UfcEvent;
import rs.ac.singidunum.pj.repo.TicketRepository;
import rs.ac.singidunum.pj.repo.UfcEventRepository;

@Service
@RequiredArgsConstructor
public class UfcEventService {
    private final UfcEventRepository repository;
    private final TicketRepository ticketRepository;
    private final VenueService venueService;

    public List<UfcEvent> getAll() {
        return repository.findAllByDeletedAtIsNull();
    }

    public Optional<UfcEvent> getById(Integer id) {
        return repository.findOneByEventIdAndDeletedAtIsNull(id);
    }

    public List<UfcEvent> getAllByVenueId(Integer venueId) {
        return repository.findAllByVenueVenueIdAndDeletedAtIsNull(venueId);
    }

    public UfcEvent create(UfcEvent entity) {
        UfcEvent event = new UfcEvent();
        event.setTitle(entity.getTitle());
        event.setHeadlineFight(entity.getHeadlineFight());
        event.setWeightClass(entity.getWeightClass());
        event.setEventDate(entity.getEventDate());
        event.setImageUrl(entity.getImageUrl());
        event.setVenue(venueService.getById(entity.getVenue().getVenueId()).orElseThrow());
        event.setCreatedAt(LocalDateTime.now());
        return repository.save(event);
    }

    public UfcEvent update(Integer id, UfcEvent entity) {
        UfcEvent event = getById(id).orElseThrow();
        event.setTitle(entity.getTitle());
        event.setHeadlineFight(entity.getHeadlineFight());
        event.setWeightClass(entity.getWeightClass());
        event.setEventDate(entity.getEventDate());
        event.setImageUrl(entity.getImageUrl());
        event.setVenue(venueService.getById(entity.getVenue().getVenueId()).orElseThrow());
        event.setUpdatedAt(LocalDateTime.now());
        return repository.save(event);
    }

    public void deleteById(Integer id) {
        UfcEvent event = getById(id).orElseThrow();
        for (Ticket ticket : ticketRepository.findAllByEventEventIdAndDeletedAtIsNull(id)) {
            ticket.setDeletedAt(LocalDateTime.now());
            ticketRepository.save(ticket);
        }
        event.setDeletedAt(LocalDateTime.now());
        repository.save(event);
    }
}
