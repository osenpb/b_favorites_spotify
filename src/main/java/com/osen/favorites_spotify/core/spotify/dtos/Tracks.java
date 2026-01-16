package com.osen.favorites_spotify.core.spotify.dtos;

import java.util.List;

public record Tracks(
        List<Item> items
) {
}
