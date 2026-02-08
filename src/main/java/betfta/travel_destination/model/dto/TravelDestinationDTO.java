package betfta.travel_destination.model.dto;

import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TravelDestinationDTO {
    private Long id;
    private String city;
    private String country;
    private int days;
    private double price;
}
