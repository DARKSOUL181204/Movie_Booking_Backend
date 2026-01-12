package com.BoxOffice.Movie.Services.User;

import com.BoxOffice.Movie.Exceptions.AlreadyExistException;
import com.BoxOffice.Movie.Exceptions.ResourceNotFoundException;
import com.BoxOffice.Movie.Models.Booking;
import com.BoxOffice.Movie.Models.User;
import com.BoxOffice.Movie.Repository.UserRepository;
import com.BoxOffice.Movie.Requests.User.CreateUserRequest;
import com.BoxOffice.Movie.Requests.User.UpdateUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {


    private final UserRepository userRepository;

    @Override
    public User createUser(CreateUserRequest request) {
        if(userRepository.findByEmail(request.getEmail()) != null){
            throw new AlreadyExistException("User Already Exist");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        userRepository.save(user);
        return user;
    }

    @Override
    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User Not Fount !!"));

    }

    @Override
    public User updateUser(UpdateUserRequest request, Long id) {
        User user = findUserById(id);
        if(user.getName().equalsIgnoreCase(request.getName())){
            throw new AlreadyExistException("Same name can not be update !!");
        }
        if(request.getName() != null && request.getName().isEmpty()){
            user.setName(request.getName());
            userRepository.save(user);
        }
        return user;

    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public List<Booking> FindUserBookingById(Long id) {
        User user = findUserById(id);
        List<Booking> bookings = user.getBookings();
        if (bookings.isEmpty()){
            throw new ResourceNotFoundException("No Booking done by : " + user);
        }
        return bookings;
    }

    @Override
    public User getUserByEmail(String email) {
            User user = userRepository.findByEmail(email);
            if(user == null){
                throw new ResourceNotFoundException("User not Found");
            }
            return user;
    }
}
