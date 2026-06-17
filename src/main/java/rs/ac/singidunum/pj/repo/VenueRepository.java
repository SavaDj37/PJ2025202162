package rs.ac.singidunum.pj.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rs.ac.singidunum.pj.entity.Venue;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Integer> {
    List<Venue> findAllByDeletedAtIsNull();

    Optional<Venue> findOneByVenueIdAndDeletedAtIsNull(Integer id);
}
