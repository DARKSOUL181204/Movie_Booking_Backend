package com.BoxOffice.Movie.Models;

import com.BoxOffice.Movie.Enum.BookingType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Getter
@Setter
@RequiredArgsConstructor
@NoArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime time ;
    private BookingType bookingType;

    @ManyToOne
    @JoinColumn(name = "userId" , nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "showId", nullable = false)
    private Show show;

    @OneToMany
    @JoinColumn(name = "booking")
    private List<Seat> seat;

}
