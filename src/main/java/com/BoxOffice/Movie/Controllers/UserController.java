package com.BoxOffice.Movie.Controllers;

import com.BoxOffice.Movie.Models.Booking;
import com.BoxOffice.Movie.Models.User;
import com.BoxOffice.Movie.Requests.User.CreateUserRequest;
import com.BoxOffice.Movie.Requests.User.UpdateUserRequest;
import com.BoxOffice.Movie.Response.ApiResponse;
import com.BoxOffice.Movie.Services.User.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/users")
public class UserController {

    private final IUserService userService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createUser(@RequestBody CreateUserRequest request){
        User user = userService.createUser(request);
        return ResponseEntity.ok(new ApiResponse("User created successfully", user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse>  findUserById(@PathVariable Long id){
        User user = userService.findUserById(id);
        return ResponseEntity.ok(new ApiResponse("User found successfully", user));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse>  updateUser(@RequestBody UpdateUserRequest request, @PathVariable Long id){
        User user = userService.updateUser(request, id);
        return ResponseEntity.ok(new ApiResponse("User updated successfully", user));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse>  deleteUserById(@PathVariable  Long id){
        userService.deleteUserById(id);
        return ResponseEntity.ok(new ApiResponse("Deleted User  successfully", null));
    }

    @GetMapping("/booking/{userId}")
    public ResponseEntity<ApiResponse>  FindUserBookingById(@PathVariable Long userId){
        List<Booking> bookings = userService.FindUserBookingById(userId);
        return ResponseEntity.ok(new ApiResponse("User found successfully", bookings));
    }

    @GetMapping("/byEmail")
    public ResponseEntity<ApiResponse>  getUserByEmail(@RequestParam String email){
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(new ApiResponse("User found by Email successfully", user));
    }


}
