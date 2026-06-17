package rs.ac.singidunum.pj.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rs.ac.singidunum.pj.entity.UfcEvent;

@Repository
public interface UfcEventRepository extends JpaRepository<UfcEvent, Integer> {
    List<UfcEvent> findAllByDeletedAtIsNull();

    Optional<UfcEvent> findOneByEventIdAndDeletedAtIsNull(Integer id);

    List<UfcEvent> findAllByVenueVenueIdAndDeletedAtIsNull(Integer venueId);
}
