package betfta.travel_destination.service;


import betfta.travel_destination.model.dto.TravelDestinationDTO;
import betfta.travel_destination.model.entity.TravelDestination;

import java.util.List;

public interface TravelDestinationService {
    TravelDestinationDTO create(TravelDestinationDTO dto);
    TravelDestinationDTO getById(Long id);
    List<TravelDestinationDTO> getAll();
    TravelDestinationDTO update(Long id, TravelDestinationDTO dto);
    void delete(Long id);
}
