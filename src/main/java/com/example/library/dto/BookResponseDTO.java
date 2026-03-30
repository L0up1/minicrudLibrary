package com.example.library.dto;

public class BookResponseDTO {
    private Long id;
    private String genre;
    private String title;
    private double price;

    public BookResponseDTO() {
    }

    public BookResponseDTO(Long id, String genre, String title, double price) {
        this.id = id;
        this.genre = genre;
        this.title = title;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
