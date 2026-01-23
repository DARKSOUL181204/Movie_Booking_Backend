package com.BoxOffice.Movie.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;


@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class Hall {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name ;

    private Integer totalCapacity;

    @OneToMany
    private List<Seat> seats;

    @OneToMany(mappedBy = "hall", cascade = CascadeType.ALL)
    private List<Show> shows;

    public void updateCapacity() {
        this.totalCapacity = (seats != null) ? seats.size() : 0;
    }

}
