package com.example.watchlist.item;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateWatchItemRequest(
    @NotNull Long tmdbId,
    @NotBlank String title
) {}
