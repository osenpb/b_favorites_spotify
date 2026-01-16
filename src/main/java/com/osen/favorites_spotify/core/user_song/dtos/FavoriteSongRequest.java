package com.osen.favorites_spotify.core.user_song.dtos;

public record FavoriteSongRequest(
        String songId,
        String songName
) {
}
