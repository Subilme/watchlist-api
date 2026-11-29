package com.example.watchlist.item;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WatchItemRepository extends JpaRepository<WatchItem, Long> {

    List<WatchItem> findByStatus(WatchStatus status);
}