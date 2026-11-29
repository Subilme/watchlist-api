package com.example.watchlist.item;

import jakarta.persistence.*;

@Entity 
@Table(name = "watch_items")
public class WatchItem {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long tmdbId;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WatchStatus status = WatchStatus.PLANNED;

    private Integer rating;

    private String note;

    protected WatchItem() {}

    public WatchItem(Long tmdbId, String title) {
        this.tmdbId = tmdbId;
        this.title = title;
    }

    public Long getId() { return id; }
    public Long getTmdbId() { return tmdbId; }
    public String getTitle() { return title; }
    public WatchStatus getStatus() { return status; }
    public Integer getRating() { return rating; }
    public String getNote() { return note; }

    public void setStatus(WatchStatus status) { this.status = status; }
    public void setRating(Integer rating) { this.rating = rating; }
    public void setNote(String note) { this.note = note; }
}
