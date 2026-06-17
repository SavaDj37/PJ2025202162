package rs.ac.singidunum.pj.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import rs.ac.singidunum.pj.entity.Ticket;
import rs.ac.singidunum.pj.repo.TicketRepository;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository repository;
    private final UfcEventService eventService;

    public List<Ticket> getAll() {
        return repository.findAllByDeletedAtIsNull();
    }

    public Optional<Ticket> getById(Integer id) {
        return repository.findOneByTicketIdAndDeletedAtIsNull(id);
    }

    public Ticket create(Ticket entity) {
        Ticket ticket = new Ticket();
        ticket.setEvent(eventService.getById(entity.getEvent().getEventId()).orElseThrow());
        ticket.setCreatedAt(LocalDateTime.now());
        return repository.save(ticket);
    }

    public Ticket pay(Integer id) {
        Ticket ticket = getById(id).orElseThrow();
        ticket.setPaidAt(LocalDateTime.now());
        return repository.save(ticket);
    }

    public void deleteById(Integer id) {
        Ticket ticket = getById(id).orElseThrow();
        ticket.setDeletedAt(LocalDateTime.now());
        repository.save(ticket);
    }
}
