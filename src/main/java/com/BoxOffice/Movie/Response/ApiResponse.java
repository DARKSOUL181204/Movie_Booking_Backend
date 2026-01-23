package com.BoxOffice.Movie.Response;


import com.BoxOffice.Movie.Models.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@Data
public class ApiResponse {
    private String message;
    private Object data;

}
