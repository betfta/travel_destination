package betfta.travel_destination.model.entity;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "travel_destinations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder



public class TravelDestination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String country;
    private int days;
    private double price;
}

