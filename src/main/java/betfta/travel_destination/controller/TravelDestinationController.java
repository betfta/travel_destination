package betfta.travel_destination.controller;

import betfta.travel_destination.model.dto.TravelDestinationDTO;
import betfta.travel_destination.service.TravelDestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class TravelDestinationController {

    private final TravelDestinationService service;

    @Autowired
    public TravelDestinationController(TravelDestinationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TravelDestinationDTO> createDestination(@RequestBody TravelDestinationDTO dto) {
        TravelDestinationDTO created = service.create(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<TravelDestinationDTO>> getAllDestinations() {
        List<TravelDestinationDTO> list = service.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TravelDestinationDTO> getDestinationById(@PathVariable Long id) {
        TravelDestinationDTO dto = service.getById(id);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TravelDestinationDTO> updateDestination(@PathVariable Long id,
                                                                  @RequestBody TravelDestinationDTO dto) {
        TravelDestinationDTO updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDestination(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Destination deleted successfully");
    }
}
