package com.osen.favorites_spotify.core.user_song.service;

import com.osen.favorites_spotify.core.song.models.Song;

import java.util.Set;

public interface UserSongService {

    boolean saveSongToFavorite(Long userId, String songId, String songName);
    boolean deleteSongFromFavorites(Long userId, String songId);
    Set<Song> findFavoriteSongsByUserId(Long userId);
}
