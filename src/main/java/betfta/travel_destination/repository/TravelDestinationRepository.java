package betfta.travel_destination.repository;


import betfta.travel_destination.model.entity.TravelDestination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TravelDestinationRepository extends JpaRepository<TravelDestination, Long> {
}
