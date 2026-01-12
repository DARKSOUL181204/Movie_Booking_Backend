package com.BoxOffice.Movie.Services.Hall;

import com.BoxOffice.Movie.Models.Hall;
import com.BoxOffice.Movie.Requests.Hall.CreateHallRequest;
import com.BoxOffice.Movie.Requests.Hall.UpdateHallRequest;

public interface IHallService {
        Hall createHall(CreateHallRequest request);
        Hall updateHall(UpdateHallRequest request, Long id);
        void deleteHall(Long id);
}
