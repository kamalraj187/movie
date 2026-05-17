package com.booking.movie.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "shows",
        indexes = {
                @Index(name = "idx_show_time", columnList = "show_start_time")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Show extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "movie_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_show_movie")
    )
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "screen_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_show_screen")
    )
    private Screen screen;

    @Column(name = "show_start_time", nullable = false)
    private LocalDateTime showStartTime;

    @Column(name = "show_end_time", nullable = false)
    private LocalDateTime showEndTime;

    @Column(nullable = false)
    private BigDecimal price;

    @OneToMany(
            mappedBy = "show",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private Set<ShowSeat> showSeats = new HashSet<>();

}