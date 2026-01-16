package com.osen.favorites_spotify.core.spotify.dtos;

import java.util.List;

public record Item(
        String id,
        Album album,
        List<Artist> artists,
        Boolean explicit,
        String name,
        String type

) {
}
