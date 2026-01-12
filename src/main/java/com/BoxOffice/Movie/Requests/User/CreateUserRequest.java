package com.BoxOffice.Movie.Requests.User;

import jakarta.annotation.Nullable;
import lombok.Data;

@Data
public class CreateUserRequest {

    private String name;
    private String email;
    private String password;
}
