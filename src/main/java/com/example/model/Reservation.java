package com.example.model;

public class Reservation {
    private Long id;
    private Long bookId;
    private String username;
    private boolean approved;


    public Reservation(Long id, Long bookId, String username, boolean approved) {
        this.id = id;
        this.bookId = bookId;
        this.username = username;
        this.approved = approved;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }
}
