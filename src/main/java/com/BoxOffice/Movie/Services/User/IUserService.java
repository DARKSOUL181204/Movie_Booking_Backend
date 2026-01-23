package com.BoxOffice.Movie.Services.User;

import com.BoxOffice.Movie.Models.Booking;
import com.BoxOffice.Movie.Models.User;
import com.BoxOffice.Movie.Requests.User.CreateUserRequest;
import com.BoxOffice.Movie.Requests.User.UpdateUserRequest;

import java.util.List;

public interface IUserService {
    User createUser(CreateUserRequest request);
    User findUserById(Long id);
    User updateUser(UpdateUserRequest request, Long id);
    void deleteUserById(Long id);
    List<Booking> FindUserBookingById(Long userId);
    User getUserByEmail(String email);
}


