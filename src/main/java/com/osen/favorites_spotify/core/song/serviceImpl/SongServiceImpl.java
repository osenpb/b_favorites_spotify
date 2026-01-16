package com.osen.favorites_spotify.core.song.serviceImpl;

import com.osen.favorites_spotify.auth.domain.exceptions.EntityNotFoundException;
import com.osen.favorites_spotify.core.song.repository.SongRepository;
import com.osen.favorites_spotify.core.spotify.dtos.Tracks;
import com.osen.favorites_spotify.core.song.models.Song;
import com.osen.favorites_spotify.core.song.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SongServiceImpl implements SongService {

    private final SongRepository songRepository;

    @Override
    public Song save(Tracks tracks) {
        return null;
    }

//    @Override
//    public Song update(Song song) {
//        return new Song();
//    }

    @Override
    public Song findById(String id) {
        return songRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Song not found with id: " + id));
    }

    @Override
    public Boolean deleteById(String id) {
        if(songRepository.findById(id).isPresent()){
            songRepository.deleteById(id);
            return true;
        }
        return false;

    }
}
