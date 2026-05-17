package com.booking.movie.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "theatres",
        indexes = {
                @Index(name = "idx_theatre_city", columnList = "city")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Theatre extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @Column(length = 500)
    private String address;

    @OneToMany(
            mappedBy = "theatre",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private Set<Screen> screens = new HashSet<>();

}