package com.example.watchlist.item;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateWatchItemRequest(
        @NotNull WatchStatus status,
        @Min(1) @Max(10) Integer rating,
        @Size(max = 500) String note
) {}