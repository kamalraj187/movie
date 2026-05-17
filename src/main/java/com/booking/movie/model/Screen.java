package com.booking.movie.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "screens")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Screen extends BaseEntity {

    @Column(name = "screen_name", nullable = false)
    private String screenName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "theatre_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_screen_theatre")
    )
    private Theatre theatre;

    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;

    @OneToMany(
            mappedBy = "screen",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private Set<Seat> seats = new HashSet<>();

}