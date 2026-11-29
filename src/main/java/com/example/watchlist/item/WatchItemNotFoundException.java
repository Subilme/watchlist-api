package com.example.watchlist.item;

public class WatchItemNotFoundException extends RuntimeException {
    public WatchItemNotFoundException(Long id) {
        super("Watch item not found with id: " + id);
    }
}
