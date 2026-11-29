package com.example.watchlist.item;

public record WatchItemResponse(
        Long id,
        Long tmdbId,
        String title,
        WatchStatus status,
        Integer rating,
        String note
) {
    public static WatchItemResponse from(WatchItem item) {
        return new WatchItemResponse(
                item.getId(), item.getTmdbId(), item.getTitle(),
                item.getStatus(), item.getRating(), item.getNote());
    }
}