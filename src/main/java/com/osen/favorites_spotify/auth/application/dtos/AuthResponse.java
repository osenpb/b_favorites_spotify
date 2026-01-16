package com.osen.favorites_spotify.auth.application.dtos;

public record AuthResponse(
        UserResponse userResponse,
        String token

) {
}
