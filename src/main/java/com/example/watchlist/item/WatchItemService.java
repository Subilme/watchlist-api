package com.example.watchlist.item;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service 
public class WatchItemService { 
    private final WatchItemRepository repository;

    public WatchItemService(WatchItemRepository repository) {
        this.repository = repository;
    }
    @Transactional(readOnly = true)
    public List<WatchItemResponse> findAll(WatchStatus status) {
        List<WatchItem> items = (status == null)
                ? repository.findAll()
                : repository.findByStatus(status);
        return items.stream().map(WatchItemResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public WatchItemResponse findById(Long id) {
        return WatchItemResponse.from(getOrThrow(id));
    }

    @Transactional
    public WatchItemResponse create(CreateWatchItemRequest request) {
        WatchItem item = new WatchItem(request.tmdbId(), request.title());
        return WatchItemResponse.from(repository.save(item));
    }

    @Transactional
    public WatchItemResponse update(Long id, UpdateWatchItemRequest request) {
        WatchItem item = getOrThrow(id);
        item.setStatus(request.status());
        item.setRating(request.rating());
        item.setNote(request.note());
        return WatchItemResponse.from(item);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new WatchItemNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private WatchItem getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new WatchItemNotFoundException(id));
    }
}