package com.osen.favorites_spotify.core.spotify.dtos;

import java.util.List;

public record Album(
        List<Image> images,
        String name


) {

}
