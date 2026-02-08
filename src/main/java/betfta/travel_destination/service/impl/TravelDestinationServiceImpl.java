package betfta.travel_destination.service.impl;

import betfta.travel_destination.model.dto.TravelDestinationDTO;
import betfta.travel_destination.model.entity.TravelDestination;
import betfta.travel_destination.repository.TravelDestinationRepository;
import betfta.travel_destination.service.TravelDestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TravelDestinationServiceImpl implements TravelDestinationService {

    private final TravelDestinationRepository repository;

    @Autowired
    public TravelDestinationServiceImpl(TravelDestinationRepository repository) {
        this.repository = repository;
    }

    @Override
    public TravelDestinationDTO create(TravelDestinationDTO dto) {
        TravelDestination destination = TravelDestination.builder()
                .city(dto.getCity())
                .country(dto.getCountry())
                .days(dto.getDays())
                .price(dto.getPrice())
                .build();

        destination = repository.save(destination);
        return mapToDTO(destination);
    }

    @Override
    public TravelDestinationDTO getById(Long id) {
        TravelDestination destination = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found"));
        return mapToDTO(destination);
    }

    @Override
    public List<TravelDestinationDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TravelDestinationDTO update(Long id, TravelDestinationDTO dto) {

        TravelDestination destination = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found"));

        destination.setCity(dto.getCity());
        destination.setCountry(dto.getCountry());
        destination.setDays(dto.getDays());
        destination.setPrice(dto.getPrice());

        TravelDestination updated = repository.save(destination);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Destination not found");
        }
        repository.deleteById(id);
    }

    private TravelDestinationDTO mapToDTO(TravelDestination destination) {
        return TravelDestinationDTO.builder()
                .id(destination.getId())
                .city(destination.getCity())
                .country(destination.getCountry())
                .days(destination.getDays())
                .price(destination.getPrice())
                .build();
    }
}
